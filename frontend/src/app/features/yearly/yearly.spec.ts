import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { addYearlyFocusBucket } from '../../api/fn/yearly-controller/add-yearly-focus-bucket';
import { addYearlyWin } from '../../api/fn/yearly-controller/add-yearly-win';
import { getYearlyVisionBoard } from '../../api/fn/yearly-controller/get-yearly-vision-board';
import { updateYearlyLifeVision } from '../../api/fn/yearly-controller/update-yearly-life-vision';
import { Yearly } from './yearly';

describe('Yearly', () => {
  function baseBoard() {
    return {
      year: 2026,
      lifeVision: 'See the world',
      yearlyGoals: 'Run a marathon',
      focusNeeded: 'Deep work blocks',
      changesNeeded: 'Fewer late nights',
      reading: 'Atomic Habits',
      wins: ['Shipped the dashboard'],
      focusBuckets: [{ id: 1, title: 'Health', information: 'Lift three times a week' }],
    };
  }

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { text?: string; title?: string } }) => {
        if (fn === getYearlyVisionBoard) {
          return Promise.resolve(baseBoard());
        }
        if (fn === updateYearlyLifeVision) {
          return Promise.resolve({ ...baseBoard(), lifeVision: params.body?.text });
        }
        if (fn === addYearlyWin) {
          return Promise.resolve({
            ...baseBoard(),
            wins: [...baseBoard().wins, params.body?.text ?? ''],
          });
        }
        if (fn === addYearlyFocusBucket) {
          return Promise.resolve({
            ...baseBoard(),
            focusBuckets: [
              ...baseBoard().focusBuckets,
              { id: 2, title: params.body?.title, information: undefined },
            ],
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders the current years board, wins, and focus buckets', async () => {
    await TestBed.configureTestingModule({
      imports: [Yearly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Yearly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('2026');
    expect(text).toContain('Shipped the dashboard');
    expect(text).toContain('Health');
    expect(text).toContain('Lift three times a week');
  });

  it('saves the life vision panel', async () => {
    await TestBed.configureTestingModule({
      imports: [Yearly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Yearly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.lifeVisionInput.set('New vision');
    component.saveLifeVision();
    await fixture.whenStable();
    fixture.detectChanges();

    expect(component.lifeVisionInput()).toBe('New vision');
  });

  it('adds a win and shows it in the list', async () => {
    await TestBed.configureTestingModule({
      imports: [Yearly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Yearly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.newWinInput.set('Paid off the car');
    component.addWin();
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent ?? '').toContain('Paid off the car');
  });

  it('adds a focus bucket and shows it in the list', async () => {
    await TestBed.configureTestingModule({
      imports: [Yearly],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Yearly);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.newFocusBucketTitle.set('Finance');
    component.addFocusBucket();
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent ?? '').toContain('Finance');
  });
});
