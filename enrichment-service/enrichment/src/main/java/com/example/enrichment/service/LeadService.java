package com.example.enrichment.service;

import com.example.enrichment.model.Lead;
import com.example.enrichment.repository.LeadRepository;
import org.springframework.stereotype.Service;

@Service
public class LeadService {

    private final LeadRepository leadRepository;

    public LeadService(LeadRepository leadRepository) {
        this.leadRepository = leadRepository;
    }

    public Lead enrichLead(Lead lead) {
        // Simulated enrichment logic
        lead.setName("John Doe");
        lead.setCompany("Cisco");
        lead.setPhone("9999999999");

        return leadRepository.save(lead);
    }
}
