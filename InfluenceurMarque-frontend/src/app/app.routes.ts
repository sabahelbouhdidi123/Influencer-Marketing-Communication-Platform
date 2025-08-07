import { Routes } from '@angular/router';
import { IndexComponent } from './index/index.component';
import { CompleteRegistrationComponent } from './complete-registration/complete-registration.component';
import { HomeComponent } from './home/home.component';
import { NavbarComponent } from './navbar/navbar.component';

export const routes: Routes = [
    { path: '', component: IndexComponent },
    { path: 'complete-registration', component: CompleteRegistrationComponent},
    { path: 'home', component: HomeComponent },
    { path: 'userSpace', component: NavbarComponent },
];
