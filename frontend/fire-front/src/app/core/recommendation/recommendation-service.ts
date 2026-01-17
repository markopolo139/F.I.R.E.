import {computed, Injectable, signal} from '@angular/core';
import SockJS from 'sockjs-client/dist/sockjs';
import {BehaviorSubject, interval, Subscription} from 'rxjs';
import {Client, IMessage} from '@stomp/stompjs';
import {ProcessedUnit} from './ProcessedUnit';
import {toSignal} from '@angular/core/rxjs-interop';
import {LogEvent} from './LogEvent';

@Injectable({
  providedIn: 'root',
})
export class RecommendationService {
  private stompClient: Client;
  private unitsSubject = new BehaviorSubject<ProcessedUnit[]>([]);

  public units = toSignal(this.unitsSubject);

  private logEventsSubject = new BehaviorSubject<LogEvent[]>([]);

  public logEvents = toSignal(this.logEventsSubject);

  private startTime: number | null = null;
  private timerSubscription?: Subscription;

  public recommendationTime = signal<number>(0);
  public isProcessing = signal<boolean>(false);

  public formattedTime = computed(() => (this.recommendationTime() / 1000).toFixed(2) + 's');

  constructor() {
    this.stompClient = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8080/websocket'),
      debug: (str) => console.log(str),
      reconnectDelay: 5000,
      heartbeatIncoming: 4000,
      heartbeatOutgoing: 4000,
    });

    this.stompClient.onConnect = (frame) => {
      console.log('Connected: ' + frame);

      this.stompClient.subscribe('/topic/recommendation', (message: IMessage) => {
        const newUnits = JSON.parse(message.body);
        this.appendUnits(newUnits);
      });

      this.stompClient.subscribe('/topic/recommendation/final', (message: IMessage) => {
        this.stopTimer();
        console.log('Final recommendation received');
        this.unitsSubject.next(JSON.parse(message.body));
      });

      this.stompClient.subscribe('/topic/recommender-logs', (message: IMessage) => {
        console.log("Intermediate step")
        this.deconstructLogData(JSON.parse(message.body));
      });
    };

    this.stompClient.activate();
  }

  public requestRecommendation(reportData: any) {
    this.unitsSubject.next([]);
    this.logEventsSubject.next([]);
    this.startTimer();

    this.stompClient.publish({
      destination: '/app/recommend',
      body: JSON.stringify(reportData)
    });
  }

  private appendUnits(newUnits: ProcessedUnit[]) {
    const currentUnits = this.unitsSubject.getValue();
    this.unitsSubject.next([...currentUnits, ...newUnits]);
  }

  private startTimer() {
    this.stopTimer();
    this.isProcessing.set(true);
    this.startTime = performance.now();

    this.timerSubscription = interval(50).subscribe(() => {
      if (this.startTime) {
        this.recommendationTime.set(Math.round(performance.now() - this.startTime));
      }
    });
  }

  private stopTimer() {
    this.timerSubscription?.unsubscribe();
    this.isProcessing.set(false);

    if (this.startTime) {
      this.recommendationTime.set(Math.round(performance.now() - this.startTime));
    }
  }

  private deconstructLogData(json: any): void {
    const logEvent = json.message;
    const currentLogEvents = this.logEventsSubject.getValue();
    switch (logEvent) {
      case 'Raw Report':
        console.log(json.rawReport);

        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "RawReport",
            data: json.rawReport
          }
        ]);
        break;

      case 'Units With Estimated Travel Time':
        const units = json.units.map((unit: any) => unit.name);
        console.log(units);

        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "UnitsWithEstimatedTravelTime",
            data: units
          }
        ]);
        break;

      case 'Processed Units':
        const processedUnits: any[] = json.processedUnits;
        const unitsWithTimes = processedUnits.map((pu: any) => ({
          name: pu.unit.name,
          estimatedTravelDuration: pu.estimatedTravelDuration
        }));
        console.log(unitsWithTimes);

        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "ProcessedUnits",
            data: unitsWithTimes
          }
        ]);
        break;

      case 'Processed Report':
        console.log(json.processedReport.classificationResult);
        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "ProcessedReport",
            data: json.processedReport.classificationResult
          }
        ]);
        break;

      case 'Required Vehicle Types':
        console.log(json.requiredVehicleTypes);
        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "RequiredVehicleTypes",
            data: json.requiredVehicleTypes
          }
        ]);
        break;

      case 'Additional Units With Estimated Travel Time':
        const additionalUnits = json.units.map((unit: any) => unit.name);
        console.log(additionalUnits);

        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "AdditionalUnitsWithEstimatedTravelTime",
            data: additionalUnits
          }
        ]);
        break;

      case 'Additional Processed Units':
        const additionalProcessedUnits: any[] = json.processedUnits;
        const additionalUnitsWithTimes = additionalProcessedUnits.map((pu: any) => ({
          name: pu.unit.name,
          estimatedTravelDuration: pu.estimatedTravelDuration
        }));
        console.log(additionalUnitsWithTimes);

        this.logEventsSubject.next([
          ...currentLogEvents,
          {
            type: "AdditionalProcessedUnits",
            data: additionalUnitsWithTimes
          }
        ]);
        break;
    }
  }

}
