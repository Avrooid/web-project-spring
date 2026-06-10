export interface AuthRequest {
  email: string;
  password: string;
}

export interface RegisterRequest extends AuthRequest {
  name: string;
  phone: string;
}

export interface AuthResponse {
  id: number;
  name: string;
  email: string;
  roles: string[];
  token: string;
}
