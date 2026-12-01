import { Component, inject } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-header',
  standalone: true,
  template: `
    <header class="bg-blue-900 text-white px-6 py-3 flex justify-between items-center shadow">
      <span class="font-bold text-lg tracking-wide">DormManager</span>
      <div class="flex items-center gap-4 text-sm">
        @if (auth.currentUser()) {
          <span>{{ auth.currentUser() }}</span>
          <button (click)="onLogout()" class="bg-blue-700 hover:bg-blue-600 px-3 py-1 rounded">
            Вийти
          </button>
        }
      </div>
    </header>
  `
})
export class HeaderComponent {
  auth = inject(AuthService);
  private router = inject(Router);

  onLogout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
