package com.ankitbharadwaj.creditunderwriting.dto;



public class CreditSuggestionResponse {
    private String suggestion;
    private String reason;

    public CreditSuggestionResponse(String suggestion, String reason) {
        this.suggestion = suggestion;
        this.reason = reason;
    }
}
