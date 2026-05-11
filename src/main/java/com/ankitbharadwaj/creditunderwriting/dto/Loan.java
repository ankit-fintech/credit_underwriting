package com.ankitbharadwaj.creditunderwriting.dto;


import java.math.BigDecimal;

public class Loan {
    private Double interestRate;
    private BigDecimal loanAmount;
    private String purpose;
    private Boolean isCollateralFree;
    private Long tenure;
    private String repaymentFrequency;

    public Loan(Double interestRate, BigDecimal loanAmount, String purpose, Boolean isCollateralFree, Long tenure, String repaymentFrequency) {
        this.interestRate = interestRate;
        this.loanAmount = loanAmount;
        this.purpose = purpose;
        this.isCollateralFree = isCollateralFree;
        this.tenure = tenure;
        this.repaymentFrequency = repaymentFrequency;
    }

    public Loan() {
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public String getPurpose() {
        return purpose;
    }

    public Boolean getCollateralFree() {
        return isCollateralFree;
    }

    public Long getTenure() {
        return tenure;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }
}