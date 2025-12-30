import {Component, inject, signal} from '@angular/core';
import {ReportForm} from '../report-form/report-form';
import {RawReport} from '../../core/recommendation/RawReport';
import {JsonPipe} from '@angular/common';
import {RecommendationService} from '../../core/recommendation/recommendation-service';
import {Ranking} from '../ranking/ranking';

@Component({
  selector: 'ff-demo-dashboard',
  imports: [
    ReportForm,
    JsonPipe,
    Ranking
  ],
  templateUrl: './demo-dashboard.html',
  styleUrl: './demo-dashboard.scss',
})
export default class DemoDashboard {
  private readonly recommendationService = inject(RecommendationService);
  protected readonly rawReport = signal<RawReport | undefined>(undefined);
  protected readonly units = this.recommendationService.units;

  public getRecommendation(rawReport: RawReport) :void {
    this.rawReport.set(rawReport);
    this.recommendationService.requestRecommendation(rawReport);
  }
}
