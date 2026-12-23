import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { listHabits } from '../../api/fn/habits-controller/list-habits';
import { addHabit as addHabitFn } from '../../api/fn/habits-controller/add-habit';
import { toggleHabitDay as toggleHabitDayFn } from '../../api/fn/habits-controller/toggle-habit-day';
import { HabitWeekResponse } from '../../api/models/habit-week-response';

const WEEKDAY_LABELS = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];

function currentWeekDates(): string[] {
  const today = new Date();
  const dayIndex = (today.getDay() + 6) % 7; // Monday = 0 ... Sunday = 6
  const monday = new Date(today);
  monday.setDate(today.getDate() - dayIndex);

  const dates: string[] = [];
  for (let i = 0; i < 7; i++) {
    const day = new Date(monday);
    day.setDate(monday.getDate() + i);
    dates.push(day.toISOString().slice(0, 10));
  }
  return dates;
}

function formatMonthDay(date: string): string {
  const [, month, day] = date.split('-');
  return `${month}/${day}`;
}

function weekRangeLabel(weekDates: string[]): string {
  const monday = weekDates[0];
  const sunday = weekDates[weekDates.length - 1];
  return `Mon ${formatMonthDay(monday)} - Sun ${formatMonthDay(sunday)}`;
}

@Component({
  selector: 'app-habits',
  templateUrl: './habits.html',
})
export class Habits {
  private readonly api = inject(Api);

  protected readonly habits = signal<HabitWeekResponse[]>([]);
  protected readonly weekDates = currentWeekDates();
  protected readonly weekRangeLabel = weekRangeLabel(this.weekDates);
  protected readonly weekdayLabels = WEEKDAY_LABELS;
  protected readonly newHabitName = signal('');

  constructor() {
    this.loadHabits();
  }

  isChecked(habit: HabitWeekResponse, date: string): boolean {
    return (habit.checkedDates ?? []).includes(date);
  }

  setNewHabitName(value: string): void {
    this.newHabitName.set(value);
  }

  addHabit(): void {
    const name = this.newHabitName().trim();
    if (!name) {
      return;
    }
    this.api.invoke(addHabitFn, { body: { name } }).then((added) => {
      this.habits.update((habits) => [...habits, added]);
      this.newHabitName.set('');
    });
  }

  toggleDay(habitId: number, date: string): void {
    this.api.invoke(toggleHabitDayFn, { id: habitId, date }).then((updated) => {
      this.habits.update((habits) =>
        habits.map((habit) => (habit.id === habitId ? updated : habit)),
      );
    });
  }

  private loadHabits(): void {
    this.api.invoke(listHabits, {}).then((habits) => this.habits.set(habits));
  }
}
