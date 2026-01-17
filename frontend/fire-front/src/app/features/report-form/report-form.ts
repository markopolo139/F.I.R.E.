import {Component, inject, output} from '@angular/core';
import {FormBuilder, ReactiveFormsModule, Validators} from '@angular/forms';
import {RawReport} from '../../core/recommendation/RawReport';
import {MatInputModule} from '@angular/material/input';
import {
  MatDatepickerModule,
} from '@angular/material/datepicker';
import {DateAdapter, provideNativeDateAdapter} from '@angular/material/core';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatTimepickerModule} from '@angular/material/timepicker';
import {MatButton} from '@angular/material/button';


@Component({
  selector: 'ff-report-form',
  imports: [
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatDatepickerModule,
    MatTimepickerModule,
    MatButton,
  ],
  providers: [
    provideNativeDateAdapter()
  ],
  templateUrl: './report-form.html',
  styleUrl: './report-form.scss',
})
export class ReportForm {
  private readonly _adapter = inject<DateAdapter<unknown, unknown>>(DateAdapter);
  public rawReport = output<RawReport>();

  protected readonly form = inject(FormBuilder).nonNullable.group({
    reportDate: [new Date(), Validators.required],
    reportTime: [new Date(), Validators.required],
    location: ['', Validators.required],
    description: ['', Validators.required],
  });

  constructor() {
    this._adapter.setLocale('pl-PL');
  }

  protected sendReport(): void {
    if (this.form.invalid) return;

    const {reportDate, reportTime, location, description} = this.form.getRawValue();
    reportDate.setHours(reportTime.getHours(), reportTime.getMinutes(), reportTime.getSeconds());

    this.rawReport.emit({
      reportTime: this.toLocalISOString(reportDate),
      location,
      description,
    });
  }

  protected fillExample(): void {
    const exampleDate = new Date(2026, 0, 10);

    const exampleTime = new Date();
    exampleTime.setHours(3, 33, 0, 0);

    this.form.patchValue({
      reportDate: exampleDate,
      reportTime: exampleTime,
      location: 'Grzebienisko Lipowa 8',
      description: 'Pożar mieszkania na 4 piętrze'
    });
  }

  private toLocalISOString(date: Date): string {
    const pad = (n: number) => n.toString().padStart(2, '0');

    const year = date.getFullYear();
    const month = pad(date.getMonth() + 1);
    const day = pad(date.getDate());
    const hours = pad(date.getHours());
    const minutes = pad(date.getMinutes());
    const seconds = pad(date.getSeconds());

    return `${year}-${month}-${day}T${hours}:${minutes}:${seconds}`;
  }
}
