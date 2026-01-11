import {Component, computed, input} from '@angular/core';
import {ProcessedUnit} from '../../core/recommendation/ProcessedUnit';
import {MatCardModule} from '@angular/material/card';
import {MatListModule} from '@angular/material/list';
import {MatButton} from '@angular/material/button';
import {DurationPipe} from '../../shared/duration-pipe';
import {MatIcon} from '@angular/material/icon';

@Component({
  selector: 'ff-recommended-unit',
  imports: [
    MatCardModule, MatListModule, MatButton, DurationPipe, MatIcon
  ],
  templateUrl: './recommended-unit.html',
  styleUrl: './recommended-unit.scss',
})
export class RecommendedUnit {
  readonly unit = input.required<ProcessedUnit>();
  protected readonly coveredVehicleTypes = computed(() => this.unit().vehicleTypes.filter(v => this.unit().explanation.coveredVehicles.includes(v)))
  protected readonly otherVehicleTypes = computed(() => this.unit().vehicleTypes.filter(v => !this.unit().explanation.coveredVehicles.includes(v)))
}
