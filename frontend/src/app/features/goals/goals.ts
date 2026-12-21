import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { list } from '../../api/fn/goals-controller/list';
import { updateProgress as updateProgressFn } from '../../api/fn/goals-controller/update-progress';
import { GoalResponse } from '../../api/models/goal-response';

@Component({
  selector: 'app-goals',
  templateUrl: './goals.html',
})
export class Goals {
  private readonly api = inject(Api);

  protected readonly goals = signal<GoalResponse[]>([]);
  private readonly progressInputs = signal<Record<number, string>>({});

  constructor() {
    this.loadGoals();
  }

  progressInput(goalId: number): string {
    return this.progressInputs()[goalId] ?? '';
  }

  setProgressInput(goalId: number, value: string): void {
    this.progressInputs.update((inputs) => ({ ...inputs, [goalId]: value }));
  }

  updateProgress(goalId: number): void {
    const progressPercent = Number(this.progressInput(goalId));
    if (!Number.isFinite(progressPercent)) {
      return;
    }
    this.api.invoke(updateProgressFn, { id: goalId, body: { progressPercent } }).then((updated) => {
      this.goals.update((goals) => goals.map((goal) => (goal.id === goalId ? updated : goal)));
    });
  }

  private loadGoals(): void {
    this.api.invoke(list, {}).then((goals) => this.goals.set(goals));
  }
}
