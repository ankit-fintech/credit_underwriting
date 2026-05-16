package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class Indebtedness {
    @NotNull(message = "Default status in the last 12 months is required")
    private Boolean isDefaultInLast12Months;

    @NotNull(message = "Active MFI loan count is required")
    @Min(value = 0, message = "Active MFI loan count cannot be negative")
    private Long activeMfiLoanCount;

    @NotBlank(message = "Account Aggregator ID cannot be blank")
    private String accountAggregatorId;

    @NotNull(message = "Credit score is required")
    @Min(value = 300, message = "Credit score must be at least 300")
    @Max(value = 900, message = "Credit score cannot exceed 900")
    private Long creditScore;

    @NotNull(message = "Existing monthly EMI is required")
    @DecimalMin(value = "0.00", message = "Existing monthly EMI cannot be negative")
    @Digits(integer = 12, fraction = 2, message = "Existing monthly EMI format is invalid")
    private BigDecimal existingMonthlyEmi;

    @NotNull(message = "Outstanding principal is required")
    @Min(value = 0, message = "Outstanding principal cannot be negative")
    private BigDecimal outstandingPrincipal;

    public Indebtedness(Boolean isDefaultInLast12Months, Long activeMfiLoanCount, String accountAggregatorId, Long creditScore, BigDecimal existingMonthlyEmi, BigDecimal outstandingPrincipal) {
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

    public BigDecimal getOutstandingPrincipal() {
        return outstandingPrincipal;
    }
}
