package com.rayeva.aisystem.controller;

import com.rayeva.aisystem.dto.ProposalRequest;
import com.rayeva.aisystem.model.Proposal;
import com.rayeva.aisystem.service.ProposalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proposals")
public class ProposalController {

    private final ProposalService proposalService;

    public ProposalController(ProposalService proposalService) {
        this.proposalService = proposalService;
    }

    @PostMapping
    public Proposal generateProposal(@RequestBody ProposalRequest request) {
        return proposalService.generateProposal(request);
    }

    @GetMapping("/test-proposal")
    public Proposal testProposal() {

        ProposalRequest request = new ProposalRequest();
        request.setCompanyType("Corporate Event");
        request.setBudget(5000.0);

        return proposalService.generateProposal(request);
    }
}
