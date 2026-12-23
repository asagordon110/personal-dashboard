import { Component, computed, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addImprovementEntry as addImprovementEntryFn } from '../../api/fn/quarterly-controller/add-improvement-entry';
import { addQuarterlyWin } from '../../api/fn/quarterly-controller/add-quarterly-win';
import { addReadingEntry1 as addReadingEntryFn } from '../../api/fn/quarterly-controller/add-reading-entry-1';
import { getQuarterlyReview } from '../../api/fn/quarterly-controller/get-quarterly-review';
import { QuarterlyReviewResponse } from '../../api/models/quarterly-review-response';
import { NotePanel } from '../../shared/note-panel/note-panel';

interface TrainingBar {
  weekStart: string;
  daysTrained: number;
  heightPercent: number;
  best: boolean;
}

@Component({
  selector: 'app-quarterly',
  imports: [NotePanel],
  styleUrl: './quarterly.scss',
  templateUrl: './quarterly.html',
})
export class Quarterly {
  private readonly api = inject(Api);

  protected readonly review = signal<QuarterlyReviewResponse | null>(null);
  protected readonly newWin = signal('');

  protected readonly trainingBars = computed<TrainingBar[]>(() => {
    const counts = this.review()?.weeklyTrainingCounts ?? [];
    const max = Math.max(1, ...counts.map((count) => count.daysTrained ?? 0));
    return counts.map((count) => ({
      weekStart: count.weekStart ?? '',
      daysTrained: count.daysTrained ?? 0,
      heightPercent: ((count.daysTrained ?? 0) / max) * 100,
      best: count.daysTrained === max,
    }));
  });

  constructor() {
    this.loadReview();
  }

  addReadingEntry(text: string): void {
    this.api
      .invoke(addReadingEntryFn, { body: { text } })
      .then((review) => this.review.set(review));
  }

  addImprovementEntry(text: string): void {
    this.api
      .invoke(addImprovementEntryFn, { body: { text } })
      .then((review) => this.review.set(review));
  }

  setNewWin(value: string): void {
    this.newWin.set(value);
  }

  addWin(): void {
    const text = this.newWin().trim();
    if (!text) {
      return;
    }
    this.api.invoke(addQuarterlyWin, { body: { text } }).then((review) => {
      this.review.set(review);
      this.newWin.set('');
    });
  }

  private loadReview(): void {
    this.api.invoke(getQuarterlyReview, {}).then((review) => this.review.set(review));
  }
}
