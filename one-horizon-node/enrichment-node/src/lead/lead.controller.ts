import { Controller, Get, Post, Body } from '@nestjs/common';
import { LeadService } from './lead.service';
import { LeadDto } from './dto/lead.dto';
 
@Controller('leads')
export class LeadController {
  constructor(private readonly leadService: LeadService) {}
 
  @Get()
  getLeads() {
    return this.leadService.getLeads();
  }
 
  @Post()
  createLead(@Body() leadDto: LeadDto) {
    return this.leadService.createLead(leadDto);
  }
}