import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addChangesNeededEntry as addChangesNeededEntryFn } from '../../api/fn/yearly-controller/add-changes-needed-entry';
import { addFocusNeededEntry as addFocusNeededEntryFn } from '../../api/fn/yearly-controller/add-focus-needed-entry';
import { addLifeVisionEntry as addLifeVisionEntryFn } from '../../api/fn/yearly-controller/add-life-vision-entry';
import { addYearlyFocusBucket as addYearlyFocusBucketFn } from '../../api/fn/yearly-controller/add-yearly-focus-bucket';
import { addYearlyGoalEntry as addYearlyGoalEntryFn } from '../../api/fn/yearly-controller/add-yearly-goal-entry';
import { addYearlyReadingEntry as addYearlyReadingEntryFn } from '../../api/fn/yearly-controller/add-yearly-reading-entry';
import { addYearlyWin as addYearlyWinFn } from '../../api/fn/yearly-controller/add-yearly-win';
import { getYearlyVisionBoard as getYearlyVisionBoardFn } from '../../api/fn/yearly-controller/get-yearly-vision-board';
import { YearlyVisionBoardResponse } from '../../api/models/yearly-vision-board-response';
import { NotePanel } from '../../shared/note-panel/note-panel';

@Component({
  selector: 'app-yearly',
  imports: [NotePanel],
  styleUrl: './yearly.scss',
  templateUrl: './yearly.html',
})
export class Yearly {
  private readonly api = inject(Api);

  protected readonly board = signal<YearlyVisionBoardResponse | null>(null);

  readonly newWinInput = signal('');
  readonly newFocusBucketTitle = signal('');
  readonly newFocusBucketInformation = signal('');

  constructor() {
    this.api.invoke(getYearlyVisionBoardFn, {}).then((response) => this.board.set(response));
  }

  addLifeVisionEntry(text: string): void {
    this.api
      .invoke(addLifeVisionEntryFn, { body: { text } })
      .then((response) => this.board.set(response));
  }

  addYearlyGoalEntry(text: string): void {
    this.api
      .invoke(addYearlyGoalEntryFn, { body: { text } })
      .then((response) => this.board.set(response));
  }

  addFocusNeededEntry(text: string): void {
    this.api
      .invoke(addFocusNeededEntryFn, { body: { text } })
      .then((response) => this.board.set(response));
  }

  addChangesNeededEntry(text: string): void {
    this.api
      .invoke(addChangesNeededEntryFn, { body: { text } })
      .then((response) => this.board.set(response));
  }

  addYearlyReadingEntry(text: string): void {
    this.api
      .invoke(addYearlyReadingEntryFn, { body: { text } })
      .then((response) => this.board.set(response));
  }

  addWin(): void {
    const text = this.newWinInput();
    if (!text.trim()) {
      return;
    }
    this.api.invoke(addYearlyWinFn, { body: { text } }).then((response) => {
      this.board.set(response);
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
      this.board.set(response);
      this.newFocusBucketTitle.set('');
      this.newFocusBucketInformation.set('');
    });
  }
}
