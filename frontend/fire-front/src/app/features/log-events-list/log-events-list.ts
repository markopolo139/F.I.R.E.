import {Component, input} from '@angular/core';
import {LogEvent} from '../../core/recommendation/LogEvent';
import {JsonPipe} from '@angular/common';

@Component({
  selector: 'ff-log-events-list',
  imports: [
    JsonPipe
  ],
  templateUrl: './log-events-list.html',
  styleUrl: './log-events-list.scss',
})
export class LogEventsList {
  public readonly logEvents = input<LogEvent[] | undefined>(undefined);
}
