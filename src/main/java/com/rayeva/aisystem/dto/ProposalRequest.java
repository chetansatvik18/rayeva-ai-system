package com.rayeva.aisystem.dto;

public class ProposalRequest {

    private String companyType;
    private Double budget;

    public ProposalRequest() {}

    public String getCompanyType() {
        return companyType;
    }

    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }
}