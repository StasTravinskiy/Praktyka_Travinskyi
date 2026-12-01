import { Component, EventEmitter, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { DormitoryApiService } from '../../core/services/dormitory-api.service';

@Component({
  selector: 'app-room-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <form [formGroup]="roomForm" (ngSubmit)="onSubmit()" class="space-y-3 p-4 bg-white rounded-xl border">
      <h3 class="font-bold text-slate-800">Додати кімнату</h3>
      <div>
        <label class="block text-sm font-medium">Номер кімнати *</label>
        <input formControlName="roomNumber" placeholder="Напр. 308" class="w-full border rounded px-3 py-2" />
        @if (roomForm.get('roomNumber')?.invalid && roomForm.get('roomNumber')?.touched) {
          <small class="text-red-600">Введіть коректний номер кімнати (2–4 символи).</small>
        }
      </div>
      <div class="grid grid-cols-2 gap-3">
        <div>
          <label class="block text-sm font-medium">Поверх (1–9) *</label>
          <input type="number" formControlName="floor" class="w-full border rounded px-3 py-2" />
        </div>
        <div>
          <label class="block text-sm font-medium">Місткість (1–4) *</label>
          <input type="number" formControlName="capacity" class="w-full border rounded px-3 py-2" />
        </div>
      </div>
      <button type="submit" [disabled]="roomForm.invalid"
              class="w-full bg-blue-600 text-white py-2 rounded-lg disabled:opacity-50">
        Зберегти кімнату
      </button>
    </form>
  `
})
export class RoomFormComponent {
  private fb = inject(FormBuilder);
  private api = inject(DormitoryApiService);
  @Output() roomCreated = new EventEmitter<void>();

  roomForm = this.fb.nonNullable.group({
    roomNumber: ['', [Validators.required, Validators.pattern(/^[0-9]{2,4}[A-Za-zА-Яа-я]?$/)]],
    floor: [1, [Validators.required, Validators.min(1), Validators.max(9)]],
    capacity: [2, [Validators.required, Validators.min(1), Validators.max(4)]],
    status: ['AVAILABLE' as const]
  });

  onSubmit(): void {
    if (this.roomForm.invalid) return;
    this.api.createRoom(this.roomForm.getRawValue()).subscribe(() => {
      this.roomForm.reset({ floor: 1, capacity: 2, status: 'AVAILABLE' });
      this.roomCreated.emit();
    });
  }
}
