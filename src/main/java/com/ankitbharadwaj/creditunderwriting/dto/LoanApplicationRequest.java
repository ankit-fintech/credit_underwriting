
package com.ankitbharadwaj.creditunderwriting.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoanApplicationRequest {
    @NotNull @Valid
    private Loan loanDataObject;
    @NotNull @Valid
    private Application applicationDataObject;
     @Valid
    private GroupDetails groupDetailsDataObject;
    @NotNull @Valid
    private Compliance complianceDataObject;
    @NotNull @Valid
    private Borrower borrowerDataObject;
    @NotNull @Valid
    private HouseHold householdDataObject;
    @NotNull @Valid
    private Indebtedness indebtednessDataObject;
    @NotNull @Valid
    private Verification verificationDataObject;

    public Loan getLoanDataObject() {
        return loanDataObject;
    }

    public Application getApplicationDataObject() {
        return applicationDataObject;
    }

    public GroupDetails getGroupDetailsDataObject() {
        return groupDetailsDataObject;
    }

    public Compliance getComplianceDataObject() {
        return complianceDataObject;
    }

    public Borrower getBorrowerDataObject() {
        return borrowerDataObject;
    }

    public HouseHold getHouseholdDataObject() {
        return householdDataObject;
    }

    public Indebtedness getIndebtednessDataObject() {
        return indebtednessDataObject;
    }

    public Verification getVerificationDataObject() {
        return verificationDataObject;
    }
}

