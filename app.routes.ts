import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { LoginComponent } from './features/auth/login.component';
import { RoomListComponent } from './features/rooms/room-list.component';
import { TicketListComponent } from './features/tickets/ticket-list.component';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'rooms', component: RoomListComponent, canActivate: [authGuard] },
  { path: 'tickets', component: TicketListComponent, canActivate: [authGuard] },
  { path: '', redirectTo: 'rooms', pathMatch: 'full' },
  { path: '**', redirectTo: 'rooms' }
];
