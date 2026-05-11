package com.ankitbharadwaj.creditunderwriting.dto;


import javax.swing.plaf.basic.BasicIconFactory;
import java.math.BigDecimal;

public class Compliance {
    private Long insurancePremium;
    private Double apr;
    private Long coolingOffDays;
    private Long prepaymentPenalty;
    private BigDecimal processingFee;
    private Boolean isKfsAccepted;

    public Compliance(Long insurancePremium, Double apr, Long coolingOffDays, Long prepaymentPenalty, BigDecimal processingFee, Boolean isKfsAccepted) {
        this.insurancePremium = insurancePremium;
        this.apr = apr;
        this.coolingOffDays = coolingOffDays;
        this.prepaymentPenalty = prepaymentPenalty;
        this.processingFee = processingFee;
        this.isKfsAccepted = isKfsAccepted;
    }

    public Compliance() {
    }

    public Long getInsurancePremium() {
        return insurancePremium;
    }

    public Double getApr() {
        return apr;
    }

    public Long getCoolingOffDays() {
        return coolingOffDays;
    }

    public Long getPrepaymentPenalty() {
        return prepaymentPenalty;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public Boolean getKfsAccepted() {
        return isKfsAccepted;
    }
}