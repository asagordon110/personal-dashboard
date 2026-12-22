import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'today' },
  { path: 'today', loadComponent: () => import('./features/today/today').then((m) => m.Today) },
  {
    path: 'calendar',
    loadComponent: () => import('./features/calendar/calendar').then((m) => m.Calendar),
  },
  {
    path: 'training',
    loadComponent: () => import('./features/training/training').then((m) => m.Training),
  },
  {
    path: 'nutrition',
    loadComponent: () => import('./features/nutrition/nutrition').then((m) => m.Nutrition),
  },
  { path: 'goals', loadComponent: () => import('./features/goals/goals').then((m) => m.Goals) },
  { path: 'money', loadComponent: () => import('./features/money/money').then((m) => m.Money) },
  {
    path: 'bucket-list',
    loadComponent: () => import('./features/bucket-list/bucket-list').then((m) => m.BucketList),
  },
  {
    path: 'habits',
    loadComponent: () => import('./features/habits/habits').then((m) => m.Habits),
  },
  {
    path: 'weekly',
    loadComponent: () => import('./features/weekly/weekly').then((m) => m.Weekly),
  },
  {
    path: 'quarterly',
    loadComponent: () => import('./features/quarterly/quarterly').then((m) => m.Quarterly),
  },
  {
    path: 'yearly',
    loadComponent: () => import('./features/yearly/yearly').then((m) => m.Yearly),
  },
];
