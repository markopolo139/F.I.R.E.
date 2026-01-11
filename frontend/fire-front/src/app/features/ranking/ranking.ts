import {Component, input} from '@angular/core';
import {ProcessedUnit} from '../../core/recommendation/ProcessedUnit';
import {RecommendedUnit} from '../recommended-unit/recommended-unit';

@Component({
  selector: 'ff-ranking',
  imports: [
    RecommendedUnit
  ],
  templateUrl: './ranking.html',
  styleUrl: './ranking.scss',
})
export class Ranking {
  public readonly units = input<ProcessedUnit[] | undefined>(undefined);
}
