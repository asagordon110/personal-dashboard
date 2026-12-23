import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { addImprovementEntry } from '../../api/fn/quarterly-controller/add-improvement-entry';
import { addQuarterlyWin } from '../../api/fn/quarterly-controller/add-quarterly-win';
import { addReadingEntry1 } from '../../api/fn/quarterly-controller/add-reading-entry-1';
import { getQuarterlyReview } from '../../api/fn/quarterly-controller/get-quarterly-review';
import { Quarterly } from './quarterly';

describe('Quarterly', () => {
  const seededReview = {
    year: 2026,
    quarter: 4,
    readingEntries: ['Reading Atomic Habits'],
    improvementEntries: ['Sleep earlier'],
    wins: ['Shipped the dashboard'],
    goals: [{ id: 1, title: 'Read 12 books', targetDate: '2026-11-01', progressPercent: 0 }],
    weeklyTrainingCounts: [
      { weekStart: '2026-10-05', daysTrained: 3 },
      { weekStart: '2026-10-12', daysTrained: 5 },
    ],
  };

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { text: string } }) => {
        if (fn === getQuarterlyReview) {
          return Promise.resolve(seededReview);
        }
        if (fn === addReadingEntry1) {
          return Promise.resolve({
            ...seededReview,
            readingEntries: [...seededReview.readingEntries, params.body?.text ?? ''],
          });
        }
        if (fn === addImprovementEntry) {
          return Promise.resolve({
            ...seededReview,
            improvementEntries: [...seededReview.improvementEntries, params.body?.text ?? ''],
          });
        }
        if (fn === addQuarterlyWin) {
          return Promise.resolve({
            ...seededReview,
            wins: [...seededReview.wins, params.body?.text ?? ''],
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders the current quarter, panels, goals, training chart, and wins', async () => {
    await TestBed.configureTestingModule({
      imports: [Quarterly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Quarterly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Q4 2026');
    expect(text).toContain('Reading Atomic Habits');
    expect(text).toContain('Sleep earlier');
    expect(text).toContain('Shipped the dashboard');
    expect(text).toContain('Read 12 books');

    const bars = (fixture.nativeElement as HTMLElement).querySelectorAll('.training-bar');
    expect(bars.length).toBe(2);
  });

  it('adds a reading entry via the note panel', async () => {
    await TestBed.configureTestingModule({
      imports: [Quarterly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Quarterly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.addReadingEntry('New reading entry');
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('New reading entry');
  });

  it('adds a win and clears the input', async () => {
    await TestBed.configureTestingModule({
      imports: [Quarterly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Quarterly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setNewWin('Ran a 10k');
    component.addWin();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Ran a 10k');
    const input = (fixture.nativeElement as HTMLElement).querySelector(
      '.win-input',
    ) as HTMLInputElement;
    expect(input.value).toBe('');
  });
});
