package com.ankitbharadwaj.creditunderwriting.dto;


public class Borrower {
    private Boolean negativeListMatch;
    private Boolean isRelatedParty;
    private String gender;
    private String customerId;
    private Long age;

    public Boolean getNegativeListMatch() {
        return negativeListMatch;
    }

    public Boolean getRelatedParty() {
        return isRelatedParty;
    }

    public String getGender() {
        return gender;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Long getAge() {
        return age;
    }
}
