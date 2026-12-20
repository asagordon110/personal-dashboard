import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { plan } from '../../api/fn/training-controller/plan';
import { logSet } from '../../api/fn/training-controller/log-set';
import { exerciseHistory } from '../../api/fn/training-controller/exercise-history';
import { Training } from './training';

describe('Training', () => {
  function apiStub(options: {
    sessions?: string[];
    deloadWeek?: boolean;
    recentSets?: {
      date: string;
      exerciseName: string;
      setNumber: number;
      reps: number;
      weightLb: number;
    }[];
    suggestedNextWeightLb?: number;
  }) {
    return {
      invoke: (fn: { PATH?: string }) => {
        if (fn === plan) {
          return Promise.resolve({
            sessions: options.sessions ?? [],
            deloadWeek: options.deloadWeek ?? false,
          });
        }
        if (fn === logSet) {
          return Promise.resolve({
            date: '2026-12-20',
            exerciseName: 'Bench Press',
            setNumber: 1,
            reps: 10,
            weightLb: 135,
            repRangeLow: 8,
            repRangeHigh: 10,
          });
        }
        if (fn === exerciseHistory) {
          return Promise.resolve({
            recentSets: options.recentSets ?? [],
            suggestedNextWeightLb: options.suggestedNextWeightLb,
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('builds a weekly plan and renders the sessions', async () => {
    await TestBed.configureTestingModule({
      imports: [Training],
      providers: [{ provide: Api, useValue: apiStub({ sessions: ['PUSH', 'PULL'] }) }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Training);
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.buildPlan();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('PUSH');
    expect(text).toContain('PULL');
  });

  it('flags a deload week', async () => {
    await TestBed.configureTestingModule({
      imports: [Training],
      providers: [
        { provide: Api, useValue: apiStub({ sessions: ['FULL_BODY'], deloadWeek: true }) },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Training);
    fixture.detectChanges();

    fixture.componentInstance.buildPlan();
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent ?? '').toContain('Deload week');
  });

  it('logs a set and shows the next-load suggestion', async () => {
    await TestBed.configureTestingModule({
      imports: [Training],
      providers: [
        {
          provide: Api,
          useValue: apiStub({
            recentSets: [
              {
                date: '2026-12-20',
                exerciseName: 'Bench Press',
                setNumber: 1,
                reps: 10,
                weightLb: 135,
              },
            ],
            suggestedNextWeightLb: 140,
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Training);
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.exerciseNameInput.set('Bench Press');
    component.weightInput.set('135');
    component.repsInput.set('10');
    component.logSet();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('140');
  });
});
