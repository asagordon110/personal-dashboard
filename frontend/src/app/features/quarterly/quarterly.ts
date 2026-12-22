import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addQuarterlyWin } from '../../api/fn/quarterly-controller/add-quarterly-win';
import { getQuarterlyReview } from '../../api/fn/quarterly-controller/get-quarterly-review';
import { updateQuarterlyReading } from '../../api/fn/quarterly-controller/update-quarterly-reading';
import { QuarterlyReviewResponse } from '../../api/models/quarterly-review-response';

@Component({
  selector: 'app-quarterly',
  templateUrl: './quarterly.html',
})
export class Quarterly {
  private readonly api = inject(Api);

  protected readonly review = signal<QuarterlyReviewResponse | null>(null);
  protected readonly readingInput = signal('');
  protected readonly newWin = signal('');

  constructor() {
    this.loadReview();
  }

  setReadingInput(value: string): void {
    this.readingInput.set(value);
  }

  saveReading(): void {
    this.api
      .invoke(updateQuarterlyReading, { body: { text: this.readingInput() } })
      .then((updated) => this.review.set(updated));
  }

  setNewWin(value: string): void {
    this.newWin.set(value);
  }

  addWin(): void {
    const text = this.newWin().trim();
    if (!text) {
      return;
    }
    this.api.invoke(addQuarterlyWin, { body: { text } }).then((updated) => {
      this.review.set(updated);
      this.newWin.set('');
    });
  }

  private loadReview(): void {
    this.api.invoke(getQuarterlyReview, {}).then((review) => {
      this.review.set(review);
      this.readingInput.set(review.reading ?? '');
    });
  }
}
