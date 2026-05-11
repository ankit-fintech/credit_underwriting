package com.ankitbharadwaj.creditunderwriting.dto;


import java.math.BigDecimal;

public class Loan {
    private Double interestRate;
    private BigDecimal loanAmount;
    private String purpose;
    private Boolean isCollateralFree;
    private Long tenure;
    private String repaymentFrequency;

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