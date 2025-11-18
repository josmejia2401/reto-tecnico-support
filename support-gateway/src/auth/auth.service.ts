import { Injectable } from '@nestjs/common';
import { HttpService } from '@nestjs/axios';
import { firstValueFrom } from 'rxjs';
import { LoginDto } from './dto/login.dto';

@Injectable()
export class AuthService {
  private backendUrl = process.env.BACKEND_URL || 'http://localhost:8080/api';

  constructor(private readonly http: HttpService) {}

  async login(dto: LoginDto): Promise<any> {
    const obs$ = this.http.post(`${this.backendUrl}/auth/login`, dto);
    const { data } = await firstValueFrom(obs$);
    return data; // { token: '...' }
  }
}
