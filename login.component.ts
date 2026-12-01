import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <div class="max-w-md mx-auto mt-12 bg-white p-6 rounded-xl shadow border">
      <h1 class="text-xl font-bold mb-4 text-slate-800">Вхід у систему гуртожитку</h1>
      @if (error()) {
        <div class="mb-3 p-2.5 bg-red-50 text-red-700 text-sm rounded">{{ error() }}</div>
      }
      <form [formGroup]="form" (ngSubmit)="onSubmit()" class="space-y-4">
        <div>
          <label class="block text-sm font-medium mb-1">Email</label>
          <input type="email" formControlName="email" class="w-full border rounded px-3 py-2" />
        </div>
        <div>
          <label class="block text-sm font-medium mb-1">Пароль</label>
          <input type="password" formControlName="password" class="w-full border rounded px-3 py-2" />
        </div>
        <button type="submit" [disabled]="form.invalid"
                class="w-full bg-blue-600 text-white py-2 rounded-lg font-medium disabled:opacity-50">
          Увійти
        </button>
      </form>
    </div>
  `
})
export class LoginComponent {
  private fb = inject(FormBuilder);
  private auth = inject(AuthService);
  private router = inject(Router);
  error = signal<string | null>(null);

  form = this.fb.nonNullable.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required]
  });

  onSubmit(): void {
    if (this.form.invalid) return;
    const { email, password } = this.form.getRawValue();
    this.auth.login(email, password).subscribe({
      next: () => this.router.navigate(['/rooms']),
      error: () => this.error.set('Невірний email або пароль')
    });
  }
}
