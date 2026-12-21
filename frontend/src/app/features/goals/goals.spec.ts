import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { list } from '../../api/fn/goals-controller/list';
import { updateProgress } from '../../api/fn/goals-controller/update-progress';
import { Goals } from './goals';

describe('Goals', () => {
  const seededGoals = [
    {
      id: 1,
      title: 'Save toward $10k, then open the accounts above',
      targetDate: '2027-12-31',
      linkedComponent: 'MONEY' as const,
      progressPercent: 0,
    },
    {
      id: 3,
      title: 'Earn AWS AI Practitioner certification',
      targetDate: '2027-12-31',
      progressPercent: 0,
    },
  ];

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { progressPercent: number } }) => {
        if (fn === list) {
          return Promise.resolve(seededGoals);
        }
        if (fn === updateProgress) {
          return Promise.resolve({
            ...seededGoals[0],
            progressPercent: params.body?.progressPercent,
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders each seeded goal', async () => {
    await TestBed.configureTestingModule({
      imports: [Goals],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Goals);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Save toward $10k');
    expect(text).toContain('Earn AWS AI Practitioner certification');
  });

  it('updates a goal progress and reflects the new value', async () => {
    await TestBed.configureTestingModule({
      imports: [Goals],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Goals);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setProgressInput(1, '40');
    component.updateProgress(1);
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('40%');
  });
});
