import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { exerciseHistory as exerciseHistoryFn } from '../../api/fn/training-controller/exercise-history';
import { logSet as logSetFn } from '../../api/fn/training-controller/log-set';
import { plan as planFn } from '../../api/fn/training-controller/plan';
import { TrainingSetResponse } from '../../api/models/training-set-response';

function today(): string {
  return new Date().toISOString().slice(0, 10);
}

@Component({
  selector: 'app-training',
  templateUrl: './training.html',
})
export class Training {
  private readonly api = inject(Api);

  readonly goalInput = signal<'MUSCLE' | 'ENDURANCE' | 'ATHLETIC'>('MUSCLE');
  readonly liftDaysInput = signal(5);
  readonly cardioDaysInput = signal(0);
  readonly weekInput = signal(1);

  protected readonly planSessions = signal<string[] | null>(null);
  protected readonly deloadWeek = signal(false);

  readonly dateInput = signal<string>(today());
  readonly exerciseNameInput = signal('');
  readonly setNumberInput = signal('1');
  readonly repsInput = signal('');
  readonly weightInput = signal('');
  readonly repRangeLowInput = signal('8');
  readonly repRangeHighInput = signal('10');

  protected readonly recentSets = signal<TrainingSetResponse[]>([]);
  protected readonly suggestedNextWeightLb = signal<number | null>(null);

  onBuildPlan(event: Event): void {
    event.preventDefault();
    this.buildPlan();
  }

  buildPlan(): void {
    this.api
      .invoke(planFn, {
        goal: this.goalInput(),
        liftDays: this.liftDaysInput(),
        cardioDays: this.cardioDaysInput(),
        week: this.weekInput(),
      })
      .then((response) => {
        this.planSessions.set(response.sessions ?? []);
        this.deloadWeek.set(response.deloadWeek ?? false);
      });
  }

  onLogSet(event: Event): void {
    event.preventDefault();
    this.logSet();
  }

  logSet(): void {
    const exerciseName = this.exerciseNameInput();
    const reps = Number(this.repsInput());
    const weightLb = Number(this.weightInput());
    if (!exerciseName || !Number.isFinite(reps) || !Number.isFinite(weightLb)) {
      return;
    }

    this.api
      .invoke(logSetFn, {
        body: {
          date: this.dateInput(),
          exerciseName,
          setNumber: Number(this.setNumberInput()),
          reps,
          weightLb,
          repRangeLow: Number(this.repRangeLowInput()),
          repRangeHigh: Number(this.repRangeHighInput()),
        },
      })
      .then(() => this.refreshExerciseHistory(exerciseName));
  }

  private refreshExerciseHistory(exerciseName: string): void {
    this.api.invoke(exerciseHistoryFn, { exercise: exerciseName }).then((response) => {
      this.recentSets.set(response.recentSets ?? []);
      this.suggestedNextWeightLb.set(response.suggestedNextWeightLb ?? null);
    });
  }
}
