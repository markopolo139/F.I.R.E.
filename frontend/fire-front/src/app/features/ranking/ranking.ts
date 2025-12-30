import {Component, input} from '@angular/core';
import {ProcessedUnit} from '../../core/recommendation/ProcessedUnit';
import {JsonPipe} from '@angular/common';

@Component({
  selector: 'ff-ranking',
  imports: [
    JsonPipe
  ],
  templateUrl: './ranking.html',
  styleUrl: './ranking.scss',
})
export class Ranking {
  public readonly units = input<ProcessedUnit[] | undefined>(undefined);
}
