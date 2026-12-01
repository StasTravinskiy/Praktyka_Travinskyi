import { Component, OnInit, inject, signal } from '@angular/core';
import { DormitoryApiService } from '../../core/services/dormitory-api.service';
import { MaintenanceTicket } from '../../shared/models/dormitory.models';

@Component({
  selector: 'app-ticket-list',
  standalone: true,
  template: `
    <div class="p-4 bg-white rounded-xl shadow-sm border">
      <h2 class="text-lg font-bold text-slate-800 mb-4">Заявки на ремонт (Helpdesk)</h2>
      <div class="space-y-3">
        @for (ticket of tickets(); track ticket.ticketId) {
          <div class="border rounded-lg p-4 flex flex-col sm:flex-row justify-between gap-3">
            <div>
              <p class="font-semibold">#{{ ticket.ticketId }} • {{ ticket.category }}</p>
              <p class="text-sm text-slate-600">{{ ticket.description }}</p>
            </div>
            <div class="flex items-center gap-2">
              <span class="text-xs font-medium px-2.5 py-1 rounded bg-amber-100 text-amber-800">
                {{ ticket.status }}
              </span>
              @if (ticket.status !== 'COMPLETED') {
                <button (click)="markCompleted(ticket.ticketId)"
                        class="text-xs bg-emerald-600 text-white px-3 py-1 rounded hover:bg-emerald-700">
                  Виконано
                </button>
              }
            </div>
          </div>
        }
      </div>
    </div>
  `
})
export class TicketListComponent implements OnInit {
  private api = inject(DormitoryApiService);
  tickets = signal<MaintenanceTicket[]>([]);

  ngOnInit(): void {
    this.api.getTickets().subscribe(data => this.tickets.set(data));
  }

  markCompleted(id: number): void {
    this.api.updateTicketStatus(id, 'COMPLETED').subscribe(updated => {
      this.tickets.update(list => list.map(t => t.ticketId === id ? updated : t));
    });
  }
}
