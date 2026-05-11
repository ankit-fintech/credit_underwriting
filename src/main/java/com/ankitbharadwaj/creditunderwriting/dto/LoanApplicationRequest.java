
package com.ankitbharadwaj.creditunderwriting.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoanApplicationRequest {
    private Loan loanDataObject;
    private Application applicationDataObject;
    private GroupDetails groupDetailsDataObject;
    private Compliance complianceDataObject;
    private Borrower borrowerDataObject;
    private HouseHold householdDataObject;
    private Indebtedness indebtednessDataObject;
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

