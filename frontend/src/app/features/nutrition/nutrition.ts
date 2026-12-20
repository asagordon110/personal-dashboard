import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { logWeight as logWeightFn } from '../../api/fn/nutrition-controller/log-weight';
import { targets as targetsFn } from '../../api/fn/nutrition-controller/targets';
import { weightLog as weightLogFn } from '../../api/fn/nutrition-controller/weight-log';
import { NutritionTargetsResponse } from '../../api/models/nutrition-targets-response';
import { WeightEntryResponse } from '../../api/models/weight-entry-response';

function today(): string {
  return new Date().toISOString().slice(0, 10);
}

@Component({
  selector: 'app-nutrition',
  templateUrl: './nutrition.html',
})
export class Nutrition {
  private readonly api = inject(Api);

  protected readonly targetsData = signal<NutritionTargetsResponse | null>(null);
  protected readonly entries = signal<WeightEntryResponse[]>([]);
  protected readonly weeklyAverageLb = signal<number | null>(null);

  readonly dateInput = signal<string>(today());
  readonly weightInput = signal<string>('');

  constructor() {
    this.loadTargets();
    this.loadWeightLog();
  }

  onSubmit(event: Event): void {
    event.preventDefault();
    this.logWeight();
  }

  logWeight(): void {
    const weightLb = Number(this.weightInput());
    if (!Number.isFinite(weightLb) || weightLb <= 0) {
      return;
    }
    this.api.invoke(logWeightFn, { body: { date: this.dateInput(), weightLb } }).then(() => {
      this.weightInput.set('');
      this.loadTargets();
      this.loadWeightLog();
    });
  }

  private loadTargets(): void {
    this.api.invoke(targetsFn, {}).then((response) => this.targetsData.set(response));
  }

  private loadWeightLog(): void {
    this.api.invoke(weightLogFn, {}).then((response) => {
      this.entries.set(response.entries ?? []);
      this.weeklyAverageLb.set(response.weeklyAverageLb ?? null);
    });
  }
}
