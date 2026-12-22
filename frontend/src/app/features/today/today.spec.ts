import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { today as todayFn } from '../../api/fn/today-controller/today';
import { Today } from './today';

describe('Today', () => {
  function apiStub(response: unknown) {
    return {
      invoke: (fn: { PATH?: string }) => {
        if (fn === todayFn) {
          return Promise.resolve(response);
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders the date and all four aggregated sections', async () => {
    await TestBed.configureTestingModule({
      imports: [Today],
      providers: [
        {
          provide: Api,
          useValue: apiStub({
            date: '2026-12-20',
            calendar: {
              events: [
                {
                  id: '1',
                  title: 'Standup',
                  start: '2026-12-20T15:00:00Z',
                  end: '2026-12-20T15:30:00Z',
                  source: 'GOOGLE',
                },
              ],
              sourceStatuses: [{ provider: 'GOOGLE', connected: true }],
            },
            todaysTrainingSets: [
              {
                date: '2026-12-20',
                exerciseName: 'Bench Press',
                setNumber: 1,
                reps: 10,
                weightLb: 135,
                repRangeLow: 8,
                repRangeHigh: 10,
              },
            ],
            nutritionTargets: { kcal: 2200, proteinG: 180, carbsG: 200, fatG: 70 },
            goals: [{ id: 1, title: 'Bench 225', targetDate: '2027-06-01', progressPercent: 40 }],
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Today);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('2026-12-20');
    expect(text).toContain('Standup');
    expect(text).toContain('Bench Press');
    expect(text).toContain('2200 kcal');
    expect(text).toContain('Bench 225');
  });

  it('shows empty-state messaging when nothing is connected or logged', async () => {
    await TestBed.configureTestingModule({
      imports: [Today],
      providers: [
        {
          provide: Api,
          useValue: apiStub({
            date: '2026-12-20',
            calendar: { events: [], sourceStatuses: [{ provider: 'GOOGLE', connected: false }] },
            todaysTrainingSets: [],
            nutritionTargets: { kcal: 2200, proteinG: 180, carbsG: 200, fatG: 70 },
            goals: [],
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Today);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Connect Google Calendar');
    expect(text).toContain('Nothing logged yet today.');
    expect(text).toContain('No goals yet.');
  });
});
