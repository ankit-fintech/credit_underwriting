package com.ankitbharadwaj.creditunderwriting.dto;


import javax.swing.plaf.basic.BasicIconFactory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class Compliance {
    @NotNull(message = "Insurance premium is required")
    @Min(value = 0, message = "Insurance premium cannot be negative")
    private Long insurancePremium;

    @NotNull(message = "APR is required")
    @Min(value = 0, message = "APR cannot be negative")
    private Double apr;

    @NotNull(message = "Cooling off days configuration is required")
    @Min(value = 0, message = "Cooling off days cannot be negative")
    private Long coolingOffDays;

    @NotNull(message = "Prepayment penalty is required")
    @Min(value = 0, message = "Prepayment penalty cannot be negative")
    private Long prepaymentPenalty;

    @NotNull(message = "Processing fee is required")
    @DecimalMin(value = "0.00", message = "Processing fee cannot be negative")
    @Digits(integer = 12, fraction = 2, message = "Processing fee format must be valid")
    private BigDecimal processingFee;

    @NotNull(message = "KFS acceptance status is required")
    @AssertTrue(message = "Key Fact Statement (KFS) must be accepted to proceed")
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