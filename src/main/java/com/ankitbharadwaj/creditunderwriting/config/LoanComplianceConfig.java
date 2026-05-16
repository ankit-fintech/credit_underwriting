package com.ankitbharadwaj.creditunderwriting.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class LoanComplianceConfig {

    @Value("${mfi.max.annual.income}")
    private BigDecimal maxMfiAnnualIncome;

    @Value("${mfi.foir.limit.percent}")
    private BigDecimal foirLimitPercent;

    @Value("${mfi.processing.fee.cap.percent}")
    private BigDecimal processingFeeCapPercent;

    @Value("${mfi.min.cooling.off.days}")
    private int minCoolingOffDays;

    @Value("${mfi.rp.materiality.threshold}")
    private BigDecimal rpMaterialityThreshold;
    @Value("${mfi.total.outstanding}")
    private BigDecimal totalOutstanding;
    @Value("${mfi.activeMfi.count}")
    private Long activeMFICount;
    @Value("${mfi.prepayment.penalty}")
    private Long prepaymentPenalty;

    public BigDecimal getMaxMfiAnnualIncome() {
        return maxMfiAnnualIncome;
    }

    public BigDecimal getFoirLimitPercent() {
        return foirLimitPercent;
    }

    public BigDecimal getProcessingFeeCapPercent() {
        return processingFeeCapPercent;
    }

    public int getMinCoolingOffDays() {
        return minCoolingOffDays;
    }

    public BigDecimal getRpMaterialityThreshold() {
        return rpMaterialityThreshold;
    }

    public BigDecimal getTotalOutstanding() {
        return totalOutstanding;
    }

    public Long getActiveMFICount() {
        return activeMFICount;
    }

    public Long getPrepaymentPenalty() {
        return prepaymentPenalty;
    }
}

