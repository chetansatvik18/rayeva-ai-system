package com.rayeva.aisystem.service;

import com.rayeva.aisystem.dto.ProposalRequest;
import com.rayeva.aisystem.model.Proposal;
import com.rayeva.aisystem.repository.ProposalRepository;
import org.springframework.stereotype.Service;

@Service
public class ProposalService {

    private final ProposalRepository proposalRepository;

    public ProposalService(ProposalRepository proposalRepository) {
        this.proposalRepository = proposalRepository;
    }

    public Proposal generateProposal(ProposalRequest request) {

        Proposal proposal = new Proposal();

        proposal.setCompanyType(request.getCompanyType());
        proposal.setBudget(request.getBudget());

        // Temporary AI logic (will be replaced later)

        proposal.setProductMix("Bamboo Cups (100 units), Compostable Plates (200 units)");

        proposal.setBudgetBreakdown("Bamboo Cups: ₹2000, Compostable Plates: ₹3000");

        proposal.setImpactSummary("Using bamboo and compostable products reduces plastic waste by approx 4kg.");

        return proposalRepository.save(proposal);
    }
}
