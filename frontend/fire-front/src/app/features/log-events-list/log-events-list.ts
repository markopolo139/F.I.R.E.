import {Component, input} from '@angular/core';
import {LogEvent} from '../../core/recommendation/LogEvent';
import {DurationPipe} from '../../shared/duration-pipe';
import {MatIcon} from '@angular/material/icon';
import {MatTooltip} from '@angular/material/tooltip';
import {MatDivider} from '@angular/material/list';
import {DatePipe} from '@angular/common';

@Component({
  selector: 'ff-log-events-list',
  imports: [
    DurationPipe,
    MatIcon,
    MatTooltip,
    MatDivider,
    DatePipe
  ],
  templateUrl: './log-events-list.html',
  styleUrl: './log-events-list.scss',
})
export class LogEventsList {
  public readonly logEvents = input<LogEvent[] | undefined>(undefined);
}
