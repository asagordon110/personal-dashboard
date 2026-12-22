import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { getWeeklyReview } from '../../api/fn/weekly-review-controller/get-weekly-review';
import { updateWeeklyMainFocus } from '../../api/fn/weekly-review-controller/update-weekly-main-focus';
import { updateWeeklyReading } from '../../api/fn/weekly-review-controller/update-weekly-reading';
import { addWeeklyWin } from '../../api/fn/weekly-review-controller/add-weekly-win';
import { Weekly } from './weekly';

describe('Weekly', () => {
  const seededReview = {
    weekStart: '2026-12-21',
    mainFocus: 'Ship the weekly review',
    reading: 'Atomic Habits, ch. 3',
    wins: ['Hit every workout'],
    gymDays: ['2026-12-21', '2026-12-23'],
  };

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { text: string } }) => {
        if (fn === getWeeklyReview) {
          return Promise.resolve(seededReview);
        }
        if (fn === updateWeeklyMainFocus) {
          return Promise.resolve({ ...seededReview, mainFocus: params.body?.text });
        }
        if (fn === updateWeeklyReading) {
          return Promise.resolve({ ...seededReview, reading: params.body?.text });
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

  it('renders the main focus, gym days, reading, and wins', async () => {
    await TestBed.configureTestingModule({
      imports: [Weekly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Weekly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const element = fixture.nativeElement as HTMLElement;
    const textareas = element.querySelectorAll('textarea');
    expect((textareas[0] as HTMLTextAreaElement).value).toBe('Ship the weekly review');
    expect((textareas[1] as HTMLTextAreaElement).value).toBe('Atomic Habits, ch. 3');
    const text = element.textContent ?? '';
    expect(text).toContain('Hit every workout');
    expect(text).toContain('Mon');
  });

  it('saves a new main focus', async () => {
    await TestBed.configureTestingModule({
      imports: [Weekly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Weekly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setMainFocusInput('New focus');
    component.saveMainFocus();
    await fixture.whenStable();
    fixture.detectChanges();

    const textarea = (fixture.nativeElement as HTMLElement).querySelector(
      'textarea',
    ) as HTMLTextAreaElement;
    expect(textarea.value).toBe('New focus');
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
