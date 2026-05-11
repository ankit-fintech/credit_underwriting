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