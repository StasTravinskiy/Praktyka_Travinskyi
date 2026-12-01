import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { HeaderComponent } from './shared/components/header/header.component';
import { SidebarComponent } from './shared/components/sidebar/sidebar.component';
import { FooterComponent } from './shared/components/footer/footer.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, HeaderComponent, SidebarComponent, FooterComponent],
  template: `
    <div class="min-h-screen flex flex-col">
      <app-header />
      <div class="flex flex-1">
        <app-sidebar />
        <main class="flex-1 p-4 md:p-6">
          <router-outlet />
        </main>
      </div>
      <app-footer />
    </div>
  `
})
export class AppComponent {}
