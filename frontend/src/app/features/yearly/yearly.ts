import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addYearlyFocusBucket as addYearlyFocusBucketFn } from '../../api/fn/yearly-controller/add-yearly-focus-bucket';
import { addYearlyWin as addYearlyWinFn } from '../../api/fn/yearly-controller/add-yearly-win';
import { getYearlyVisionBoard as getYearlyVisionBoardFn } from '../../api/fn/yearly-controller/get-yearly-vision-board';
import { updateYearlyChangesNeeded as updateYearlyChangesNeededFn } from '../../api/fn/yearly-controller/update-yearly-changes-needed';
import { updateYearlyFocusNeeded as updateYearlyFocusNeededFn } from '../../api/fn/yearly-controller/update-yearly-focus-needed';
import { updateYearlyGoals as updateYearlyGoalsFn } from '../../api/fn/yearly-controller/update-yearly-goals';
import { updateYearlyLifeVision as updateYearlyLifeVisionFn } from '../../api/fn/yearly-controller/update-yearly-life-vision';
import { updateYearlyReading as updateYearlyReadingFn } from '../../api/fn/yearly-controller/update-yearly-reading';
import { YearlyVisionBoardResponse } from '../../api/models/yearly-vision-board-response';

@Component({
  selector: 'app-yearly',
  templateUrl: './yearly.html',
})
export class Yearly {
  private readonly api = inject(Api);

  protected readonly board = signal<YearlyVisionBoardResponse | null>(null);

  readonly lifeVisionInput = signal('');
  readonly yearlyGoalsInput = signal('');
  readonly focusNeededInput = signal('');
  readonly changesNeededInput = signal('');
  readonly readingInput = signal('');
  readonly newWinInput = signal('');
  readonly newFocusBucketTitle = signal('');
  readonly newFocusBucketInformation = signal('');

  constructor() {
    this.api.invoke(getYearlyVisionBoardFn, {}).then((response) => this.applyBoard(response));
  }

  saveLifeVision(): void {
    this.api
      .invoke(updateYearlyLifeVisionFn, { body: { text: this.lifeVisionInput() } })
      .then((response) => this.applyBoard(response));
  }

  saveYearlyGoals(): void {
    this.api
      .invoke(updateYearlyGoalsFn, { body: { text: this.yearlyGoalsInput() } })
      .then((response) => this.applyBoard(response));
  }

  saveFocusNeeded(): void {
    this.api
      .invoke(updateYearlyFocusNeededFn, { body: { text: this.focusNeededInput() } })
      .then((response) => this.applyBoard(response));
  }

  saveChangesNeeded(): void {
    this.api
      .invoke(updateYearlyChangesNeededFn, { body: { text: this.changesNeededInput() } })
      .then((response) => this.applyBoard(response));
  }

  saveReading(): void {
    this.api
      .invoke(updateYearlyReadingFn, { body: { text: this.readingInput() } })
      .then((response) => this.applyBoard(response));
  }

  addWin(): void {
    const text = this.newWinInput();
    if (!text.trim()) {
      return;
    }
    this.api.invoke(addYearlyWinFn, { body: { text } }).then((response) => {
      this.applyBoard(response);
      this.newWinInput.set('');
    });
  }

  addFocusBucket(): void {
    const title = this.newFocusBucketTitle();
    if (!title.trim()) {
      return;
    }
    const information = this.newFocusBucketInformation() || undefined;
    this.api.invoke(addYearlyFocusBucketFn, { body: { title, information } }).then((response) => {
      this.applyBoard(response);
      this.newFocusBucketTitle.set('');
      this.newFocusBucketInformation.set('');
    });
  }

  private applyBoard(response: YearlyVisionBoardResponse): void {
    this.board.set(response);
    this.lifeVisionInput.set(response.lifeVision ?? '');
    this.yearlyGoalsInput.set(response.yearlyGoals ?? '');
    this.focusNeededInput.set(response.focusNeeded ?? '');
    this.changesNeededInput.set(response.changesNeeded ?? '');
    this.readingInput.set(response.reading ?? '');
  }
}
