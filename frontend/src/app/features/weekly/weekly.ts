import { Component, computed, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { getWeeklyReview } from '../../api/fn/weekly-review-controller/get-weekly-review';
import { updateWeeklyMainFocus as updateWeeklyMainFocusFn } from '../../api/fn/weekly-review-controller/update-weekly-main-focus';
import { updateWeeklyReading as updateWeeklyReadingFn } from '../../api/fn/weekly-review-controller/update-weekly-reading';
import { addWeeklyWin as addWeeklyWinFn } from '../../api/fn/weekly-review-controller/add-weekly-win';
import { WeeklyReviewResponse } from '../../api/models/weekly-review-response';

interface GymDay {
  date: string;
  label: string;
  trained: boolean;
}

@Component({
  selector: 'app-weekly',
  templateUrl: './weekly.html',
})
export class Weekly {
  private readonly api = inject(Api);

  protected readonly review = signal<WeeklyReviewResponse | null>(null);
  protected readonly mainFocusInput = signal('');
  protected readonly readingInput = signal('');
  protected readonly newWin = signal('');

  protected readonly gymDays = computed<GymDay[]>(() => {
    const review = this.review();
    if (!review?.weekStart) {
      return [];
    }
    const labels = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];
    const start = new Date(review.weekStart);
    const trainedDates = new Set(review.gymDays ?? []);
    return labels.map((label, index) => {
      const date = new Date(start);
      date.setDate(start.getDate() + index);
      const iso = date.toISOString().slice(0, 10);
      return { date: iso, label, trained: trainedDates.has(iso) };
    });
  });

  constructor() {
    this.loadReview();
  }

  setMainFocusInput(value: string): void {
    this.mainFocusInput.set(value);
  }

  setReadingInput(value: string): void {
    this.readingInput.set(value);
  }

  setNewWin(value: string): void {
    this.newWin.set(value);
  }

  saveMainFocus(): void {
    this.api
      .invoke(updateWeeklyMainFocusFn, { body: { text: this.mainFocusInput() } })
      .then((review) => this.review.set(review));
  }

  saveReading(): void {
    this.api
      .invoke(updateWeeklyReadingFn, { body: { text: this.readingInput() } })
      .then((review) => this.review.set(review));
  }

  addWin(): void {
    const text = this.newWin().trim();
    if (!text) {
      return;
    }
    this.api.invoke(addWeeklyWinFn, { body: { text } }).then((review) => {
      this.review.set(review);
      this.newWin.set('');
    });
  }

  private loadReview(): void {
    this.api.invoke(getWeeklyReview, {}).then((review) => {
      this.review.set(review);
      this.mainFocusInput.set(review.mainFocus ?? '');
      this.readingInput.set(review.reading ?? '');
    });
  }
}
