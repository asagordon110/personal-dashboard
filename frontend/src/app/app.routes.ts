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
];
