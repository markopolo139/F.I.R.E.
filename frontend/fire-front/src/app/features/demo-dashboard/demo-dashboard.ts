import {Component, inject, signal} from '@angular/core';
import {ReportForm} from '../report-form/report-form';
import {RawReport} from '../../core/recommendation/RawReport';
import {RecommendationService} from '../../core/recommendation/recommendation-service';
import {Ranking} from '../ranking/ranking';
import {LogEventsList} from '../log-events-list/log-events-list';

@Component({
  selector: 'ff-demo-dashboard',
  imports: [
    ReportForm,
    Ranking,
    LogEventsList
  ],
  templateUrl: './demo-dashboard.html',
  styleUrl: './demo-dashboard.scss',
})
export default class DemoDashboard {
  private readonly recommendationService = inject(RecommendationService);
  protected readonly rawReport = signal<RawReport | undefined>(undefined);
  protected readonly units = this.recommendationService.units;
  protected readonly logEvents = this.recommendationService.logEvents;

  public getRecommendation(rawReport: RawReport) :void {
    this.rawReport.set(rawReport);
    this.recommendationService.requestRecommendation(rawReport);
  }
}
