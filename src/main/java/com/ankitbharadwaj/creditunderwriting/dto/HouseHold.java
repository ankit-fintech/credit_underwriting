package com.ankitbharadwaj.creditunderwriting.dto;


import java.math.BigDecimal;

public class HouseHold {
    private Long earningMembers;
    private BigDecimal annualHouseHoldIncome;
    private Long memberCount;
    private String incomeSource;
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
