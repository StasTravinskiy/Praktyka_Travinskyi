import { Component, OnInit, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DormitoryApiService } from '../../core/services/dormitory-api.service';
import { Room } from '../../shared/models/dormitory.models';
import { RoomFormComponent } from './room-form.component';

@Component({
  selector: 'app-room-list',
  standalone: true,
  imports: [CommonModule, RoomFormComponent],
  template: `
    <div class="grid grid-cols-1 lg:grid-cols-3 gap-6">
      <div class="lg:col-span-2 p-4 bg-white rounded-xl shadow-sm border">
        <div class="flex flex-col sm:flex-row justify-between gap-3 mb-4">
          <h2 class="text-lg font-bold text-slate-800">Житловий фонд</h2>
          <select (change)="onStatusFilter($event)" class="border rounded-lg px-3 py-1.5 text-sm">
            <option value="ALL">Усі статуси</option>
            <option value="AVAILABLE">Вільні</option>
            <option value="OCCUPIED">Зайняті</option>
            <option value="MAINTENANCE">На ремонті</option>
          </select>
        </div>

        @if (isLoading()) { <p class="text-slate-500">Завантаження даних...</p> }
        @if (errorMessage()) { <div class="p-3 bg-red-50 text-red-700 rounded mb-3">{{ errorMessage() }}</div> }

        <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
          @for (room of filteredRooms(); track room.roomId) {
            <div class="border rounded-lg p-4 flex justify-between items-center">
              <div>
                <p class="font-semibold">Кімната {{ room.roomNumber }}</p>
                <p class="text-sm text-slate-500">Поверх {{ room.floor }} • Місць: {{ room.capacity }}</p>
                <span class="inline-block mt-1 text-xs px-2 py-0.5 rounded bg-slate-100">{{ room.status }}</span>
              </div>
              <button (click)="removeRoom(room.roomId)" class="text-red-600 hover:underline text-sm">
                Видалити
              </button>
            </div>
          }
        </div>
      </div>

      <div>
        <app-room-form (roomCreated)="loadRooms()" />
      </div>
    </div>
  `
})
export class RoomListComponent implements OnInit {
  private api = inject(DormitoryApiService);

  rooms = signal<Room[]>([]);
  selectedStatus = signal<string>('ALL');
  isLoading = signal<boolean>(false);
  errorMessage = signal<string | null>(null);

  filteredRooms = computed(() => {
    const status = this.selectedStatus();
    return status === 'ALL' ? this.rooms() : this.rooms().filter(r => r.status === status);
  });

  ngOnInit(): void { this.loadRooms(); }

  loadRooms(): void {
    this.isLoading.set(true);
    this.api.getRooms().subscribe({
      next: (data) => { this.rooms.set(data); this.isLoading.set(false); },
      error: (err) => { this.errorMessage.set(err.message); this.isLoading.set(false); }
    });
  }

  onStatusFilter(event: Event): void {
    this.selectedStatus.set((event.target as HTMLSelectElement).value);
  }

  removeRoom(id: number): void {
    if (!confirm('Ви дійсно бажаєте видалити цю кімнату?')) return;
    this.api.deleteRoom(id).subscribe({
      next: () => this.rooms.update(list => list.filter(r => r.roomId !== id)),
      error: (err) => this.errorMessage.set(err.message)
    });
  }
}
