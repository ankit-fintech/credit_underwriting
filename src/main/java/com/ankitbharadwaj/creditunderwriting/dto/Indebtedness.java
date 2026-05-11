package com.ankitbharadwaj.creditunderwriting.dto;


import java.math.BigDecimal;

public class Indebtedness {
    private Boolean isDefaultInLast12Months;
    private Long activeMfiLoanCount;
    private String accountAggregatorId;
    private Long creditScore;
    private BigDecimal existingMonthlyEmi;
    private Long outstandingPrincipal;

    public Indebtedness(Boolean isDefaultInLast12Months, Long activeMfiLoanCount, String accountAggregatorId, Long creditScore, BigDecimal existingMonthlyEmi, Long outstandingPrincipal) {
        this.isDefaultInLast12Months = isDefaultInLast12Months;
        this.activeMfiLoanCount = activeMfiLoanCount;
        this.accountAggregatorId = accountAggregatorId;
        this.creditScore = creditScore;
        this.existingMonthlyEmi = existingMonthlyEmi;
        this.outstandingPrincipal = outstandingPrincipal;
    }

    public Indebtedness() {
    }

    public Boolean getDefaultInLast12Months() {
        return isDefaultInLast12Months;
    }

    public Long getActiveMfiLoanCount() {
        return activeMfiLoanCount;
    }

    public String getAccountAggregatorId() {
        return accountAggregatorId;
    }

    public Long getCreditScore() {
        return creditScore;
    }

    public BigDecimal getExistingMonthlyEmi() {
        return existingMonthlyEmi;
    }

    public Long getOutstandingPrincipal() {
        return outstandingPrincipal;
    }
}
