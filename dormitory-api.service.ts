import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, catchError, throwError } from 'rxjs';
import { Room, MaintenanceTicket } from '../../shared/models/dormitory.models';

@Injectable({ providedIn: 'root' })
export class DormitoryApiService {
  private http = inject(HttpClient);
  private readonly apiUrl = 'http://localhost:8080/api';

  getRooms(): Observable<Room[]> {
    return this.http.get<Room[]>(`${this.apiUrl}/rooms`).pipe(catchError(this.handleError));
  }

  createRoom(room: Omit<Room, 'roomId'>): Observable<Room> {
    return this.http.post<Room>(`${this.apiUrl}/rooms`, room).pipe(catchError(this.handleError));
  }

  deleteRoom(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/rooms/${id}`).pipe(catchError(this.handleError));
  }

  getTickets(): Observable<MaintenanceTicket[]> {
    return this.http.get<MaintenanceTicket[]>(`${this.apiUrl}/tickets`).pipe(catchError(this.handleError));
  }

  updateTicketStatus(id: number, status: string): Observable<MaintenanceTicket> {
    return this.http.patch<MaintenanceTicket>(`${this.apiUrl}/tickets/${id}/status?status=${status}`, {})
      .pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse) {
    const message = error.status === 0
      ? 'Не вдалося з’єднатися із сервером. Перевірте підключення до Інтернету.'
      : `Помилка сервера (${error.status}): ${error.error?.message || 'Спробуйте пізніше.'}`;
    return throwError(() => new Error(message));
  }
}
