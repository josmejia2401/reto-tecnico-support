import { Module } from '@nestjs/common';
import { HttpModule } from '@nestjs/axios';
import { TicketsGatewayController } from './tickets-gateway.controller';
import { TicketsGatewayService } from './tickets-gateway.service';

@Module({
  imports: [HttpModule],
  controllers: [TicketsGatewayController],
  providers: [TicketsGatewayService],
})
export class TicketsGatewayModule {}
