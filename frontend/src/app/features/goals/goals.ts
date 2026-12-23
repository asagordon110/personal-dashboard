import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { complete as completeFn } from '../../api/fn/goals-controller/complete';
import { create as createFn } from '../../api/fn/goals-controller/create';
import { list } from '../../api/fn/goals-controller/list';
import { updateProgress as updateProgressFn } from '../../api/fn/goals-controller/update-progress';
import { GoalResponse } from '../../api/models/goal-response';

const TILE_IMAGES: Record<string, string> = {
  MONEY: '/images/ptheme-money.jpg',
  TRAINING: '/images/ptheme-training.jpg',
  NUTRITION: '/images/ptheme-nutrition.jpg',
};

type LinkedComponent = GoalResponse['linkedComponent'];

@Component({
  selector: 'app-goals',
  styleUrl: './goals.scss',
  templateUrl: './goals.html',
})
export class Goals {
  private readonly api = inject(Api);

  protected readonly goals = signal<GoalResponse[]>([]);
  private readonly progressInputs = signal<Record<number, string>>({});

  protected readonly newGoalTitle = signal('');
  protected readonly newGoalTargetDate = signal('');
  protected readonly newGoalLinkedComponent = signal<LinkedComponent>(undefined);
  protected readonly completingGoalIds = signal<Set<number>>(new Set());

  constructor() {
    this.loadGoals();
  }

  progressInput(goalId: number): string {
    return this.progressInputs()[goalId] ?? '';
  }

  setProgressInput(goalId: number, value: string): void {
    this.progressInputs.update((inputs) => ({ ...inputs, [goalId]: value }));
  }

  tileImage(linkedComponent: LinkedComponent): string {
    const image = (linkedComponent && TILE_IMAGES[linkedComponent]) || '/images/ptheme-general.jpg';
    return `url(${image})`;
  }

  isCompleting(goalId: number): boolean {
    return this.completingGoalIds().has(goalId);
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

  setNewGoalTitle(value: string): void {
    this.newGoalTitle.set(value);
  }

  setNewGoalTargetDate(value: string): void {
    this.newGoalTargetDate.set(value);
  }

  setNewGoalLinkedComponent(value: string): void {
    this.newGoalLinkedComponent.set(value ? (value as LinkedComponent) : undefined);
  }

  addGoal(): void {
    const title = this.newGoalTitle().trim();
    const targetDate = this.newGoalTargetDate();
    if (!title || !targetDate) {
      return;
    }
    this.api
      .invoke(createFn, {
        body: { title, targetDate, linkedComponent: this.newGoalLinkedComponent() },
      })
      .then((created) => {
        this.goals.update((goals) => [...goals, created]);
        this.newGoalTitle.set('');
        this.newGoalTargetDate.set('');
        this.newGoalLinkedComponent.set(undefined);
      });
  }

  completeGoal(goalId: number): void {
    this.completingGoalIds.update((ids) => new Set(ids).add(goalId));
    this.api.invoke(completeFn, { id: goalId }).then(() => {
      // Give the strikethrough a moment to render before the card drops out of the list.
      setTimeout(() => {
        this.goals.update((goals) => goals.filter((goal) => goal.id !== goalId));
        this.completingGoalIds.update((ids) => {
          const next = new Set(ids);
          next.delete(goalId);
          return next;
        });
      }, 500);
    });
  }

  private loadGoals(): void {
    this.api.invoke(list, {}).then((goals) => this.goals.set(goals));
  }
}
