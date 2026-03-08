package com.rayeva.aisystem.model;

import jakarta.persistence.*;

@Entity
public class Proposal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyType;
    private Double budget;

    @Column(length = 2000)
    private String productMix;

    @Column(length = 2000)
    private String budgetBreakdown;

    @Column(length = 2000)
    private String impactSummary;

    public Proposal() {}

    public Long getId() {
        return id;
    }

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

    public String getProductMix() {
        return productMix;
    }

    public void setProductMix(String productMix) {
        this.productMix = productMix;
    }

    public String getBudgetBreakdown() {
        return budgetBreakdown;
    }

    public void setBudgetBreakdown(String budgetBreakdown) {
        this.budgetBreakdown = budgetBreakdown;
    }

    public String getImpactSummary() {
        return impactSummary;
    }

    public void setImpactSummary(String impactSummary) {
        this.impactSummary = impactSummary;
    }
}
