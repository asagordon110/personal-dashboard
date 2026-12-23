import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { complete } from '../../api/fn/goals-controller/complete';
import { create } from '../../api/fn/goals-controller/create';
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
      invoke: (
        fn: { PATH?: string },
        params: {
          body?: { progressPercent?: number; title?: string; targetDate?: string };
          id?: number;
        },
      ) => {
        if (fn === list) {
          return Promise.resolve(seededGoals);
        }
        if (fn === updateProgress) {
          return Promise.resolve({
            ...seededGoals[0],
            progressPercent: params.body?.progressPercent,
          });
        }
        if (fn === create) {
          return Promise.resolve({
            id: 99,
            title: params.body?.title,
            targetDate: params.body?.targetDate,
            progressPercent: 0,
          });
        }
        if (fn === complete) {
          return Promise.resolve({ ...seededGoals[0], completed: true });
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

  it('adds a goal and reflects it in the list', async () => {
    await TestBed.configureTestingModule({
      imports: [Goals],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Goals);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setNewGoalTitle('Read 12 books');
    component.setNewGoalTargetDate('2027-06-01');
    component.addGoal();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Read 12 books');
  });

  it('completes a goal and removes it from the page', async () => {
    await TestBed.configureTestingModule({
      imports: [Goals],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Goals);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.completeGoal(1);
    await fixture.whenStable();
    fixture.detectChanges();

    let text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Save toward $10k');

    await new Promise((resolve) => setTimeout(resolve, 600));
    fixture.detectChanges();

    text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).not.toContain('Save toward $10k');
  });
});
