package com.ankitbharadwaj.creditunderwriting.dto;


public class Borrower {
    private Boolean negativeListMatch;
    private Boolean isRelatedParty;
    private String gender;
    private String customerId;
    private Long age;

    public Borrower(Boolean negativeListMatch, Boolean isRelatedParty, String gender, String customerId, Long age) {
        this.negativeListMatch = negativeListMatch;
        this.isRelatedParty = isRelatedParty;
        this.gender = gender;
        this.customerId = customerId;
        this.age = age;
    }

    public Borrower() {
    }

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
