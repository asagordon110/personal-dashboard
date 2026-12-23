import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { addFocusEntry } from '../../api/fn/weekly-review-controller/add-focus-entry';
import { addReadingEntry } from '../../api/fn/weekly-review-controller/add-reading-entry';
import { addTodoEntry } from '../../api/fn/weekly-review-controller/add-todo-entry';
import { addWeeklyWin } from '../../api/fn/weekly-review-controller/add-weekly-win';
import { getWeeklyReview } from '../../api/fn/weekly-review-controller/get-weekly-review';
import { Weekly } from './weekly';

describe('Weekly', () => {
  const seededReview = {
    weekStart: '2026-12-21',
    focusEntries: ['Ship the weekly review'],
    todoEntries: ['Finish the taxes'],
    readingEntries: ['Atomic Habits, ch. 3'],
    wins: ['Hit every workout'],
    gymDays: ['2026-12-21', '2026-12-23'],
    goals: [{ id: 1, title: 'Read 12 books', targetDate: '2026-12-25', progressPercent: 0 }],
  };

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { text: string } }) => {
        if (fn === getWeeklyReview) {
          return Promise.resolve(seededReview);
        }
        if (fn === addFocusEntry) {
          return Promise.resolve({
            ...seededReview,
            focusEntries: [...seededReview.focusEntries, params.body?.text ?? ''],
          });
        }
        if (fn === addTodoEntry) {
          return Promise.resolve({
            ...seededReview,
            todoEntries: [...seededReview.todoEntries, params.body?.text ?? ''],
          });
        }
        if (fn === addReadingEntry) {
          return Promise.resolve({
            ...seededReview,
            readingEntries: [...seededReview.readingEntries, params.body?.text ?? ''],
          });
        }
        if (fn === addWeeklyWin) {
          return Promise.resolve({
            ...seededReview,
            wins: [...seededReview.wins, params.body?.text ?? ''],
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders the note panels, gym days, goals, and wins', async () => {
    await TestBed.configureTestingModule({
      imports: [Weekly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Weekly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Ship the weekly review');
    expect(text).toContain('Finish the taxes');
    expect(text).toContain('Atomic Habits, ch. 3');
    expect(text).toContain('Hit every workout');
    expect(text).toContain('Read 12 books');
    expect(text).toContain('Mon');
  });

  it('adds a focus entry via the note panel', async () => {
    await TestBed.configureTestingModule({
      imports: [Weekly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Weekly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.addFocusEntry('New focus entry');
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('New focus entry');
  });

  it('adds a win and renders it', async () => {
    await TestBed.configureTestingModule({
      imports: [Weekly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Weekly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setNewWin('Finished the weekly review feature');
    component.addWin();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Finished the weekly review feature');
  });
});
