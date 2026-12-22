import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { addQuarterlyWin } from '../../api/fn/quarterly-controller/add-quarterly-win';
import { getQuarterlyReview } from '../../api/fn/quarterly-controller/get-quarterly-review';
import { updateQuarterlyReading } from '../../api/fn/quarterly-controller/update-quarterly-reading';
import { Quarterly } from './quarterly';

describe('Quarterly', () => {
  const seededReview = {
    year: 2026,
    quarter: 4,
    reading: 'Reading Atomic Habits',
    wins: ['Shipped the dashboard'],
  };

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { text: string } }) => {
        if (fn === getQuarterlyReview) {
          return Promise.resolve(seededReview);
        }
        if (fn === updateQuarterlyReading) {
          return Promise.resolve({ ...seededReview, reading: params.body?.text ?? '' });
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

  it('renders the current quarter, reading notes, and wins', async () => {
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
    expect(text).toContain('Shipped the dashboard');
  });

  it('saves the reading notes', async () => {
    await TestBed.configureTestingModule({
      imports: [Quarterly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Quarterly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setReadingInput('New reading notes');
    component.saveReading();
    await fixture.whenStable();
    fixture.detectChanges();

    const textarea = (fixture.nativeElement as HTMLElement).querySelector(
      'textarea',
    ) as HTMLTextAreaElement;
    expect(textarea.value).toBe('New reading notes');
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
      'input[type="text"]',
    ) as HTMLInputElement;
    expect(input.value).toBe('');
  });
});
