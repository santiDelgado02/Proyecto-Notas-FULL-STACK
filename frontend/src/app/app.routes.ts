import { Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard'; // Import your AuthGuard

export const routes: Routes = [
  // Redirect the root path to the login page
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full',
  },
  // Login page route
  {
    path: 'login',
    loadComponent: () => 
      import('./pages/login/login.component').then(m => m.LoginComponent),
  },
  // Notes routes (protected by AuthGuard)
  {
    path: 'notes',
    loadComponent: () =>
      import('./pages/notes/list-notes/list-notes.component').then(m => m.ListNotesComponent),
    canActivate: [AuthGuard],
  },
  {
    path: 'notes/create',
    loadComponent: () =>
      import('./pages/notes/create-note/create-note.component').then(m => m.CreateNoteComponent),
    canActivate: [AuthGuard],
  },
  {
    path: 'notes/edit/:id',
    loadComponent: () =>
      import('./pages/notes/edit-note/edit-note.component').then(m => m.EditNoteComponent),
    canActivate: [AuthGuard],
  },
  {
    path: 'notes/:id/categories',
    loadComponent: () =>
      import('./pages/notes/manage-categories/manage-categories.component').then(m => m.ManageCategoriesComponent),
    canActivate: [AuthGuard],
  },
  // Categories routes (protected by AuthGuard)
  {
    path: 'categories',
    loadComponent: () =>
      import('./pages/categories/list-categories/list-categories.component').then(m => m.ListCategoriesComponent),
    canActivate: [AuthGuard],
  },
  {
    path: 'categories/create',
    loadComponent: () =>
      import('./pages/categories/create-category/create-category.component').then(m => m.CreateCategoryComponent),
    canActivate: [AuthGuard],
  },
  // Wildcard route: redirect to login for unknown paths
  {
    path: '**',
    redirectTo: 'login',
  },
];
