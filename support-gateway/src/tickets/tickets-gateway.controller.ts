import { Controller, Get, Post, Put, Delete, Param, Body, Query, Headers, UseInterceptors } from '@nestjs/common';
import { TicketsGatewayService } from './tickets-gateway.service';
import { LoggingInterceptor } from '../common/logging.interceptor';

@Controller('gateway/tickets')
@UseInterceptors(LoggingInterceptor)
export class TicketsGatewayController {
  constructor(private readonly service: TicketsGatewayService) {}

  @Get()
  search(@Query() query: any, @Headers('authorization') auth?: string) {
    return this.service.search(query, auth);
  }

  @Get(':id')
  findOne(@Param('id') id: string, @Headers('authorization') auth?: string) {
    return this.service.findOne(id, auth);
  }

  @Post()
  create(@Body() body: any, @Headers('authorization') auth?: string) {
    return this.service.create(body, auth);
  }

  @Put(':id')
  update(
    @Param('id') id: string,
    @Body() body: any,
    @Headers('authorization') auth?: string,
  ) {
    return this.service.update(id, body, auth);
  }

  @Delete(':id')
  remove(@Param('id') id: string, @Headers('authorization') auth?: string) {
    return this.service.remove(id, auth);
  }
}
