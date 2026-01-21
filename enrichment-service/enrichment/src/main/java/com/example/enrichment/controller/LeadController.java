package com.example.enrichment.controller;

import com.example.enrichment.model.Lead;
import com.example.enrichment.service.LeadService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping("/enrich")
    public Lead enrichLead(@RequestBody Lead lead) {
        return leadService.enrichLead(lead);
    }
}
