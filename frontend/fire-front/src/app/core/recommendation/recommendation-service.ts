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
    const logType = json.message;
    const currentLogEvents = this.logEventsSubject.getValue();
    let eventData: any;
    let type: LogEvent['type'] | null = null;

    switch (logType) {
      case 'Raw Report':
        type = "RawReport";
        eventData = json.rawReport;
        break;

      case 'Units With Estimated Travel Time':
        type = "UnitsWithEstimatedTravelTime";
        eventData = json.units.map((unit: any) => unit.name);
        break;

      case 'Processed Units':
        type = "ProcessedUnits";
        eventData = json.processedUnits.map((pu: any) => ({
          name: pu.unit.name,
          estimatedTravelDuration: pu.estimatedTravelDuration
        }));
        break;

      case 'Processed Report':
        type = "ProcessedReport";
        eventData = json.processedReport.classificationResult;
        break;

      case 'Required Vehicle Types':
        type = "RequiredVehicleTypes";
        eventData = json.requiredVehicleTypes;
        break;

      case 'Additional Units With Estimated Travel Time':
        type = "AdditionalUnitsWithEstimatedTravelTime";
        eventData = json.units.map((unit: any) => unit.name);
        break;

      case 'Additional Processed Units':
        type = "AdditionalProcessedUnits";
        eventData = json.processedUnits.map((pu: any) => ({
          name: pu.unit.name,
          estimatedTravelDuration: pu.estimatedTravelDuration
        }));
        break;
    }

    if (type) {
      this.logEventsSubject.next([
        ...currentLogEvents,
        {
          type,
          data: eventData,
          timestamp: new Date()
        }
      ]);
    }
  }

}
