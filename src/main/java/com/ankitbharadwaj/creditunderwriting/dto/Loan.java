package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class Loan {
    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.0", message = "Interest rate cannot be negative")
    @Max(value = 100, message = "Interest rate cannot exceed 100%")
    private Double interestRate;

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "1000.0", message = "Minimum loan amount must be 1000.0")
    @Digits(integer = 12, fraction = 2, message = "Loan amount format is invalid")
    private BigDecimal loanAmount;

    @NotBlank(message = "Purpose of the loan is required")
    private String purpose;

    @NotNull(message = "Collateral status indicator is required")
    @AssertTrue(message = "MFI Loans must be collateral free")
    private Boolean isCollateralFree;

    @NotNull(message = "Tenure is required")
    @Min(value = 3, message = "Minimum tenure must be 3 months/cycles")
    private Long tenure;

    @NotBlank(message = "Repayment frequency is required")
    @Pattern(regexp = "^(WEEKLY|FORTNIGHTLY|MONTHLY)$", message = "Repayment Frequency should be WEEKLY | FORTNIGHTLY | MONTHLY")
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