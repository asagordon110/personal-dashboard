import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { today as todayFn } from '../../api/fn/today-controller/today';
import { CalendarSourceStatusResponse } from '../../api/models/calendar-source-status-response';
import { TodaySummaryResponse } from '../../api/models/today-summary-response';

@Component({
  selector: 'app-today',
  styleUrl: './today.scss',
  templateUrl: './today.html',
})
export class Today {
  private readonly api = inject(Api);

  protected readonly summary = signal<TodaySummaryResponse | null>(null);

  constructor() {
    this.api.invoke(todayFn, {}).then((response) => this.summary.set(response));
  }

  protected disconnectedSources(): CalendarSourceStatusResponse[] {
    return (this.summary()?.calendar?.sourceStatuses ?? []).filter((status) => !status.connected);
  }
}
