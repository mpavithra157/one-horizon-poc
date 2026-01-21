import { Injectable } from '@nestjs/common';
import { LeadDto } from './dto/lead.dto';
 
@Injectable()
export class LeadService {
  private leads:LeadDto[] = [];
 
  getLeads() {
    return this.leads;
  }
 
  createLead(leadDto: LeadDto) {
    this.leads.push(leadDto);
    return {
      message: 'Lead created successfully',
      lead: leadDto,
    };
  }
}