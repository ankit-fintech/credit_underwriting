package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.OffsetDateTime;

public class Application {
    @NotNull(message = "Creation timestamp is required")
    @PastOrPresent(message = "Creation timestamp cannot be in the future")
    private OffsetDateTime createdAt;

    @NotNull(message = "Top-up status indicator is required")
    private Boolean isTopUp;

    @NotBlank(message = "Application number cannot be blank")
    private String applicationNumber;

    @NotBlank(message = "Loan type cannot be blank")
    private String loanType;

    public Application(OffsetDateTime createdAt, Boolean isTopUp, String applicationNumber, String loanType) {
        this.createdAt = createdAt;
        this.isTopUp = isTopUp;
        this.applicationNumber = applicationNumber;
        this.loanType = loanType;
    }

    public Application() {
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getTopUp() {
        return isTopUp;
    }

    public String getApplicationNumber() {
        return applicationNumber;
    }

    public String getLoanType() {
        return loanType;
    }
}
