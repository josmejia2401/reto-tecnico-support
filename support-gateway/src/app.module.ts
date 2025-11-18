import { Module } from '@nestjs/common';
import { AuthModule } from './auth/auth.module';
import { UsersGatewayModule } from './users/users-gateway.module';
import { TicketsGatewayModule } from './tickets/tickets-gateway.module';

@Module({
  imports: [
    AuthModule,
    UsersGatewayModule,
    TicketsGatewayModule,
  ],
})
export class AppModule {}
