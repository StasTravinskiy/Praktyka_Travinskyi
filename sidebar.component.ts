import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive],
  template: `
    <aside class="hidden md:block w-56 bg-slate-900 text-slate-200 min-h-full p-4">
      <nav class="space-y-2">
        <a routerLink="/rooms" routerLinkActive="bg-blue-600 text-white"
           class="block px-3 py-2 rounded hover:bg-slate-800">Житловий фонд</a>
        <a routerLink="/tickets" routerLinkActive="bg-blue-600 text-white"
           class="block px-3 py-2 rounded hover:bg-slate-800">Заявки на ремонт</a>
      </nav>
    </aside>
  `
})
export class SidebarComponent {}
