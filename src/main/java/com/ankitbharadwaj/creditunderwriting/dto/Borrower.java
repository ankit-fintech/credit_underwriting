package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.*;

public class Borrower {
    @NotNull(message = "Negative list match status is required")
    @AssertFalse(message = "Borrower cannot be processed if matched with the negative list")
    private Boolean negativeListMatch;

    @NotNull(message = "Related party status is required")
    private Boolean isRelatedParty;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "^(?i)(Male|Female|Other)$", message = "Gender must be Male, Female, or Other")
    private String gender;

    @NotBlank(message = "Customer ID cannot be blank")
    private String customerId;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Borrower must be at least 18 years old")
    @Max(value = 120, message = "Age exceeds maximum limit")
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
