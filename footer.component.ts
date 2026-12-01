import { Component } from '@angular/core';

@Component({
  selector: 'app-footer',
  standalone: true,
  template: `
    <footer class="bg-white border-t text-center text-xs text-slate-500 py-3">
      © 2026 Система управління гуртожитком КНУ ім. В. Стефаника
    </footer>
  `
})
export class FooterComponent {}
