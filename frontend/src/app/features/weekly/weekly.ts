import { Component, computed, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addFocusEntry as addFocusEntryFn } from '../../api/fn/weekly-review-controller/add-focus-entry';
import { addReadingEntry as addReadingEntryFn } from '../../api/fn/weekly-review-controller/add-reading-entry';
import { addTodoEntry as addTodoEntryFn } from '../../api/fn/weekly-review-controller/add-todo-entry';
import { addWeeklyWin as addWeeklyWinFn } from '../../api/fn/weekly-review-controller/add-weekly-win';
import { getWeeklyReview } from '../../api/fn/weekly-review-controller/get-weekly-review';
import { WeeklyReviewResponse } from '../../api/models/weekly-review-response';
import { NotePanel } from '../../shared/note-panel/note-panel';

interface GymDay {
  date: string;
  label: string;
  trained: boolean;
}

@Component({
  selector: 'app-weekly',
  imports: [NotePanel],
  styleUrl: './weekly.scss',
  templateUrl: './weekly.html',
})
export class Weekly {
  private readonly api = inject(Api);

  protected readonly review = signal<WeeklyReviewResponse | null>(null);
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

  addFocusEntry(text: string): void {
    this.api.invoke(addFocusEntryFn, { body: { text } }).then((review) => this.review.set(review));
  }

  addReadingEntry(text: string): void {
    this.api
      .invoke(addReadingEntryFn, { body: { text } })
      .then((review) => this.review.set(review));
  }

  addTodoEntry(text: string): void {
    this.api.invoke(addTodoEntryFn, { body: { text } }).then((review) => this.review.set(review));
  }

  setNewWin(value: string): void {
    this.newWin.set(value);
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
    this.api.invoke(getWeeklyReview, {}).then((review) => this.review.set(review));
  }
}
