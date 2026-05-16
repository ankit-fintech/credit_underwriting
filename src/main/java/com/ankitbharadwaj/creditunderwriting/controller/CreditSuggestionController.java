package com.ankitbharadwaj.creditunderwriting.controller;
import com.ankitbharadwaj.creditunderwriting.dto.CreditSuggestionResponse;
import com.ankitbharadwaj.creditunderwriting.dto.LoanApplicationRequest;
import com.ankitbharadwaj.creditunderwriting.service.CreditSuggestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;
import java.net.http.HttpResponse;


@RestController
@RequestMapping("/api/v1/creditEngine")
public class CreditSuggestionController {

    private final CreditSuggestionService creditSuggestionService;

    public CreditSuggestionController(CreditSuggestionService creditSuggestionService) {
        this.creditSuggestionService = creditSuggestionService;
    }

    @GetMapping("/check")
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("You are the great developer");
    }
    /**
     * Entry point for Loan Underwriting.
     * Receives application data and returns an Audit-Ready decision suggestion.
     */
    @PostMapping(value = "/evaluate", consumes = "application/json")
    public ResponseEntity<CreditSuggestionResponse> evaluateLoan( @Valid @RequestBody LoanApplicationRequest request) {

        // Log the incoming request for Audit Trail (Optional but recommended)
        System.out.println("Processing Underwriting for Application: " + request.getApplicationDataObject().getApplicationNumber());

        // Call the service which contains the 100% complete RBI 2026 logic
        CreditSuggestionResponse decision = creditSuggestionService.getCreditSuggestion(request);

        // Return the structured decision with 200 OK
        // The 'reason' field in the response will contain the verification facts for auditors.
        return ResponseEntity.ok(decision);
    }
}

