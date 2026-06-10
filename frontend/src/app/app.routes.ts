import { Routes } from '@angular/router';
import { HomePageComponent } from './pages/home/home-page.component';
import { ServicesPageComponent } from './pages/services/services-page.component';
import { ContactsPageComponent } from './pages/contacts/contacts-page.component';
import { AuthPageComponent } from './pages/auth/auth-page.component';
import { AdminPageComponent } from './pages/admin/admin-page.component';
import { adminGuard } from './core/guards/admin.guard';

export const routes: Routes = [
  { path: '', component: HomePageComponent },
  { path: 'services', component: ServicesPageComponent },
  { path: 'contacts', component: ContactsPageComponent },
  { path: 'auth', component: AuthPageComponent },
  { path: 'admin', component: AdminPageComponent, canActivate: [adminGuard] },
  { path: '**', redirectTo: '' }
];
