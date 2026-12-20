import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { today as todayFn } from '../../api/fn/today-controller/today';

@Component({
  selector: 'app-today',
  templateUrl: './today.html',
})
export class Today {
  private readonly api = inject(Api);

  protected readonly date = signal<string | null>(null);

  constructor() {
    this.api.invoke(todayFn, {}).then((response) => this.date.set(response.date ?? null));
  }
}
