package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class HouseHold {
    @NotNull(message = "Number of earning members is required")
    @Min(value = 0, message = "Earning members cannot be negative")
    private Long earningMembers;

    @NotNull(message = "Annual household income is required")
    @DecimalMin(value = "0.00", message = "Annual income cannot be negative")
    @Digits(integer = 12, fraction = 2, message = "Annual income format is invalid")
    private BigDecimal annualHouseHoldIncome;

    @NotNull(message = "Total member count is required")
    @Min(value = 1, message = "Household must have at least 1 member")
    private Long memberCount;

    @NotBlank(message = "Income source is required")
    private String incomeSource;

    @NotNull(message = "Monthly family income is required")
    @DecimalMin(value = "0.00", message = "Monthly income cannot be negative")
    @Digits(integer = 12, fraction = 2, message = "Monthly income format is invalid")
    private BigDecimal monthlyFamilyIncome;

    public HouseHold(Long earningMembers, BigDecimal annualHouseHoldIncome, Long memberCount, String incomeSource, BigDecimal monthlyFamilyIncome) {
        this.earningMembers = earningMembers;
        this.annualHouseHoldIncome = annualHouseHoldIncome;
        this.memberCount = memberCount;
        this.incomeSource = incomeSource;
        this.monthlyFamilyIncome = monthlyFamilyIncome;
    }

    public HouseHold() {
    }

    public Long getEarningMembers() {
        return earningMembers;
    }

    public BigDecimal getAnnualHouseHoldIncome() {
        return annualHouseHoldIncome;
    }

    public Long getMemberCount() {
        return memberCount;
    }

    public String getIncomeSource() {
        return incomeSource;
    }

    public BigDecimal getMonthlyFamilyIncome() {
        return monthlyFamilyIncome;
    }
}
