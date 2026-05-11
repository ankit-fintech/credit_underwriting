package com.ankitbharadwaj.creditunderwriting.dto;


import java.time.OffsetDateTime;

public class Application {
    private OffsetDateTime createdAt;
    private Boolean isTopUp;
    private String applicationNumber;
    private String loanType; // Microfinance or Individual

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
