import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { events as eventsFn } from '../../api/fn/calendar-controller/events';
import { CalendarEventResponse } from '../../api/models/calendar-event-response';
import { CalendarSourceStatusResponse } from '../../api/models/calendar-source-status-response';

type View = 'today' | 'week';

function startOfDay(date: Date): Date {
  const start = new Date(date);
  start.setHours(0, 0, 0, 0);
  return start;
}

function startOfWeek(date: Date): Date {
  const start = startOfDay(date);
  start.setDate(start.getDate() - start.getDay());
  return start;
}

@Component({
  selector: 'app-calendar',
  templateUrl: './calendar.html',
})
export class Calendar {
  private readonly api = inject(Api);

  protected readonly view = signal<View>('today');
  protected readonly events = signal<CalendarEventResponse[]>([]);
  protected readonly sourceStatuses = signal<CalendarSourceStatusResponse[]>([]);

  constructor() {
    this.load();
  }

  setView(view: View): void {
    this.view.set(view);
    this.load();
  }

  protected disconnectedSources(): CalendarSourceStatusResponse[] {
    return this.sourceStatuses().filter((status) => !status.connected);
  }

  private load(): void {
    const now = new Date();
    const start = this.view() === 'today' ? startOfDay(now) : startOfWeek(now);
    const end = new Date(start);
    end.setDate(end.getDate() + (this.view() === 'today' ? 1 : 7));

    this.api
      .invoke(eventsFn, { start: start.toISOString(), end: end.toISOString() })
      .then((response) => {
        this.events.set(response.events ?? []);
        this.sourceStatuses.set(response.sourceStatuses ?? []);
      });
  }
}
