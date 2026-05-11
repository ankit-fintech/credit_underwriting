package com.ankitbharadwaj.creditunderwriting.dto;



public class CreditSuggestionResponse {
    private String suggestion;
    private String reason;

    public CreditSuggestionResponse(String suggestion, String reason) {
        this.suggestion = suggestion;
        this.reason = reason;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
