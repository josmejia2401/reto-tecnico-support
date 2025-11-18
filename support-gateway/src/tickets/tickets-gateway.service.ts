import { Injectable } from '@nestjs/common';
import { HttpService } from '@nestjs/axios';
import { firstValueFrom } from 'rxjs';

@Injectable()
export class TicketsGatewayService {
  private backendUrl = process.env.BACKEND_URL || 'http://localhost:8080/api';

  constructor(private readonly http: HttpService) {}

  private buildHeaders(auth?: string) {
    return auth ? { Authorization: auth } : {};
  }

  async search(query: any, auth?: string): Promise<any> {
    const obs$ = this.http.get(`${this.backendUrl}/tickets`, {
      params: query,
      headers: this.buildHeaders(auth),
    });
    const { data } = await firstValueFrom(obs$);
    return data;
  }

  async findOne(id: string, auth?: string): Promise<any> {
    const obs$ = this.http.get(`${this.backendUrl}/tickets/${id}`, {
      headers: this.buildHeaders(auth),
    });
    const { data } = await firstValueFrom(obs$);
    return data;
  }

  async create(body: any, auth?: string): Promise<any> {
    const obs$ = this.http.post(`${this.backendUrl}/tickets`, body, {
      headers: this.buildHeaders(auth),
    });
    const { data } = await firstValueFrom(obs$);
    return data;
  }

  async update(id: string, body: any, auth?: string): Promise<any> {
    const obs$ = this.http.put(`${this.backendUrl}/tickets/${id}`, body, {
      headers: this.buildHeaders(auth),
    });
    const { data } = await firstValueFrom(obs$);
    return data;
  }

  async remove(id: string, auth?: string): Promise<any> {
    const obs$ = this.http.delete(`${this.backendUrl}/tickets/${id}`, {
      headers: this.buildHeaders(auth),
    });
    const { data } = await firstValueFrom(obs$);
    return data;
  }
}
