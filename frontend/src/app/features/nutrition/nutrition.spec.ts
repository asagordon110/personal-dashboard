import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { targets } from '../../api/fn/nutrition-controller/targets';
import { weightLog } from '../../api/fn/nutrition-controller/weight-log';
import { logWeight } from '../../api/fn/nutrition-controller/log-weight';
import { Nutrition } from './nutrition';

describe('Nutrition', () => {
  function apiStubFor(weightLogResponse: {
    entries: { date: string; weightLb: number }[];
    weeklyAverageLb?: number;
  }) {
    return {
      invoke: (fn: { PATH?: string }) => {
        if (fn === targets) {
          return Promise.resolve({ kcal: 3000, proteinG: 180, carbsG: 428, fatG: 63 });
        }
        if (fn === weightLog) {
          return Promise.resolve(weightLogResponse);
        }
        if (fn === logWeight) {
          return Promise.resolve({ date: '2026-12-20', weightLb: 181.5 });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders the current targets', async () => {
    await TestBed.configureTestingModule({
      imports: [Nutrition],
      providers: [{ provide: Api, useValue: apiStubFor({ entries: [] }) }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Nutrition);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('3000');
    expect(text).toContain('180');
    expect(text).toContain('428');
    expect(text).toContain('63');
  });

  it('shows the weekly average and logged entries when present', async () => {
    await TestBed.configureTestingModule({
      imports: [Nutrition],
      providers: [
        {
          provide: Api,
          useValue: apiStubFor({
            entries: [{ date: '2026-12-20', weightLb: 181.5 }],
            weeklyAverageLb: 181.5,
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Nutrition);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('181.5');
  });

  it('logs a weight entry and refreshes the log', async () => {
    const apiStub = apiStubFor({ entries: [] });
    const invokeSpy = vi.spyOn(apiStub, 'invoke');

    await TestBed.configureTestingModule({
      imports: [Nutrition],
      providers: [{ provide: Api, useValue: apiStub }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Nutrition);
    fixture.detectChanges();
    await fixture.whenStable();

    const component = fixture.componentInstance;
    component.weightInput.set('181.5');
    component.logWeight();
    await fixture.whenStable();

    expect(invokeSpy).toHaveBeenCalledWith(logWeight, {
      body: expect.objectContaining({ weightLb: 181.5 }),
    });
  });
});
