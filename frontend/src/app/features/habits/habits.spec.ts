import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { listHabits } from '../../api/fn/habits-controller/list-habits';
import { addHabit } from '../../api/fn/habits-controller/add-habit';
import { toggleHabitDay } from '../../api/fn/habits-controller/toggle-habit-day';
import { Habits } from './habits';

describe('Habits', () => {
  const seededHabits = [{ id: 1, name: 'Read', checkedDates: ['2026-12-21'] }];

  function apiStub() {
    return {
      invoke: (
        fn: { PATH?: string },
        params: { body?: { name: string }; id?: number; date?: string },
      ) => {
        if (fn === listHabits) {
          return Promise.resolve(seededHabits);
        }
        if (fn === addHabit) {
          return Promise.resolve({ id: 2, name: params.body?.name, checkedDates: [] });
        }
        if (fn === toggleHabitDay) {
          return Promise.resolve({
            id: params.id,
            name: 'Read',
            checkedDates: [params.date],
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders each seeded habit', async () => {
    await TestBed.configureTestingModule({
      imports: [Habits],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Habits);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Read');
  });

  it('shows the week range as Mon MM/DD - Sun MM/DD', async () => {
    await TestBed.configureTestingModule({
      imports: [Habits],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Habits);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toMatch(/Mon \d{2}\/\d{2} - Sun \d{2}\/\d{2}/);
  });

  it('adds a habit and reflects it in the list', async () => {
    await TestBed.configureTestingModule({
      imports: [Habits],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Habits);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setNewHabitName('Meditate');
    component.addHabit();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Meditate');
  });

  it('toggles a day and reflects the updated checked dates', async () => {
    await TestBed.configureTestingModule({
      imports: [Habits],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Habits);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const checkbox: HTMLInputElement = (fixture.nativeElement as HTMLElement).querySelector(
      'input[type="checkbox"]',
    )!;
    checkbox.checked = true;
    checkbox.dispatchEvent(new Event('change'));
    await fixture.whenStable();
    fixture.detectChanges();

    const updatedCheckbox: HTMLInputElement = (fixture.nativeElement as HTMLElement).querySelector(
      'input[type="checkbox"]',
    )!;
    expect(updatedCheckbox.checked).toBe(true);
  });
});
