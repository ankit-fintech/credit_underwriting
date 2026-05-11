package com.ankitbharadwaj.creditunderwriting.dto;


import java.math.BigDecimal;

public class Indebtedness {
    private Boolean isDefaultInLast12Months;
    private Long activeMfiLoanCount;
    private String accountAggregatorId;
    private Long creditScore;
    private BigDecimal existingMonthlyEmi;
    private Long outstandingPrincipal;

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
