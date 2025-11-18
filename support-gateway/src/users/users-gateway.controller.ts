import { Controller, Get, Post, Put, Delete, Param, Body, Headers, UseInterceptors } from '@nestjs/common';
import { UsersGatewayService } from './users-gateway.service';
import { LoggingInterceptor } from '../common/logging.interceptor';

@Controller('gateway/users')
@UseInterceptors(LoggingInterceptor)
export class UsersGatewayController {
  constructor(private readonly service: UsersGatewayService) {}

  @Get()
  findAll(@Headers('authorization') auth?: string) {
    return this.service.findAll(auth);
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
