import {Injectable} from '@angular/core';
import SockJS from 'sockjs-client/dist/sockjs';
import {BehaviorSubject} from 'rxjs';
import {Client, IMessage} from '@stomp/stompjs';
import {ProcessedUnit} from './ProcessedUnit';
import {toSignal} from '@angular/core/rxjs-interop';

@Injectable({
  providedIn: 'root',
})
export class RecommendationService {
  private stompClient: Client;
  private unitsSubject = new BehaviorSubject<ProcessedUnit[]>([]);

  public units = toSignal(this.unitsSubject)

  constructor() {
    this.stompClient = new Client({
      webSocketFactory: () => new SockJS('http://localhost:4200/websocket'),
      debug: (str) => console.log(str),
      reconnectDelay: 5000,
      heartbeatIncoming: 4000,
      heartbeatOutgoing: 4000,
    });

    this.stompClient.onConnect = (frame) => {
      console.log('Connected: ' + frame);

      this.stompClient.subscribe('/topic/recommendation', (message: IMessage) => {
        const newUnits = JSON.parse(message.body);
        console.log(message.body)
        this.appendUnits(newUnits);
      });

      this.stompClient.subscribe('/topic/recommendation/final', (message: IMessage) => {
        console.log('Final recommendation received');
        this.unitsSubject.next(JSON.parse(message.body));
        console.log(message.body);
      });
    };

    this.stompClient.activate();
  }

  public requestRecommendation(reportData: any) {
    this.unitsSubject.next([]);

    this.stompClient.publish({
      destination: '/app/recommend',
      body: JSON.stringify(reportData)
    });
  }

  private appendUnits(newUnits: ProcessedUnit[]) {
    const currentUnits = this.unitsSubject.getValue();
    this.unitsSubject.next([...currentUnits, ...newUnits]);
  }

}
