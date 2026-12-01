export interface Room {
  roomId: number;
  roomNumber: string;
  floor: number;
  capacity: number;
  status: 'AVAILABLE' | 'OCCUPIED' | 'MAINTENANCE';
}

export interface MaintenanceTicket {
  ticketId: number;
  category: string;
  description: string;
  status: 'NEW' | 'IN_PROGRESS' | 'COMPLETED';
  createdAt: string;
}

export interface AuthResponse {
  token: string;
  role: string;
  fullName: string;
  expiresIn: number;
}
