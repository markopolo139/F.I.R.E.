import {Routes} from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./features/demo-dashboard/demo-dashboard'),
  },
  {
    path: 'test',
    loadComponent: () => import('./features/test/test'),
  },
  {
    path: '**',
    redirectTo: 'test'
  }
];
