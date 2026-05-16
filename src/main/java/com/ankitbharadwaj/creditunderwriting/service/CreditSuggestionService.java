package com.ankitbharadwaj.creditunderwriting.service;
import com.ankitbharadwaj.creditunderwriting.dto.CreditSuggestionResponse;
import com.ankitbharadwaj.creditunderwriting.dto.LoanApplicationRequest;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
@Validated
@Service
public class CreditSuggestionService {
    private static final BigDecimal MAX_MFI_ANNUAL_INCOME = new BigDecimal("300000");
    private static final BigDecimal FOIR_LIMIT_PERCENT = new BigDecimal("0.50");
    private static final BigDecimal PROCESSING_FEE_CAP_PERCENT = new BigDecimal("0.01"); // 1% benchmark
    private static final int MIN_COOLING_OFF_DAYS = 3;
    private static final BigDecimal RP_MATERIALITY_THRESHOLD = new BigDecimal("50000000"); // ₹5 Crore

    public CreditSuggestionResponse getCreditSuggestion(LoanApplicationRequest request) {

        if (request.getHouseholdDataObject().getAnnualHouseHoldIncome().compareTo(MAX_MFI_ANNUAL_INCOME) > 0) {
            return new CreditSuggestionResponse("REJECT", "Non-MFI: Annual Household Income exceeds ₹3,00,000 ceiling.");
        }
        BigDecimal monthlyIncome = request.getHouseholdDataObject().getMonthlyFamilyIncome();
        BigDecimal existingObligations = request.getIndebtednessDataObject().getExistingMonthlyEmi();
        BigDecimal estimatedNewEmi = new BigDecimal(calculateEmi((request.getLoanDataObject().getLoanAmount()).doubleValue(), request.getLoanDataObject().getInterestRate(), request.getLoanDataObject().getTenure().intValue())).round(MathContext.DECIMAL32);

        BigDecimal totalDebtBurden = existingObligations.add(estimatedNewEmi).round(MathContext.DECIMAL32);
        BigDecimal maxAllowableDebt = monthlyIncome.multiply(FOIR_LIMIT_PERCENT).round(MathContext.DECIMAL32);
        BigDecimal estimatedFoir = (totalDebtBurden.divide(maxAllowableDebt, RoundingMode.HALF_UP))
                .multiply(new BigDecimal(100))
                .round(MathContext.DECIMAL32);
        if (totalDebtBurden.compareTo(maxAllowableDebt) > 0) {
            return new CreditSuggestionResponse("REJECT", "Capacity Violation: Total EMI exceeds 50% of Monthly Household Income.");
        }

        // 3. 2026 RELATED PARTY AMENDMENT: Materiality & Approval
        // Transactions above threshold require Board/Committee approval (not Audit Committee).
        if (request.getBorrowerDataObject().getRelatedParty()) {
            if (request.getLoanDataObject().getLoanAmount().compareTo(RP_MATERIALITY_THRESHOLD) >= 0) {
                return new CreditSuggestionResponse("REFER", "RP Materiality: Requires Board/Dedicated Committee Sanction (RBI 2026).");
            }
            return new CreditSuggestionResponse("REFER", "Related Party: Route to Competent Authority per Board-Approved RP Policy.");
        }
        if (!request.getLoanDataObject().getCollateralFree()) {
            return new CreditSuggestionResponse("REJECT", "MFI Loan Should be Collateral Free");
        }

        // 4. PRICING & TRANSPARENCY: KFS & Processing Fee
        // KFS must be valid for at least 3 working days for tenors >= 7 days.
        if (!request.getComplianceDataObject().getKfsAccepted()) {
            return new CreditSuggestionResponse("HOLD", "Pending: Borrower acknowledgment of Key Fact Statement (KFS) required.");
        }

        BigDecimal feeCap = request.getLoanDataObject().getLoanAmount().multiply(PROCESSING_FEE_CAP_PERCENT);
        if (request.getComplianceDataObject().getProcessingFee().compareTo(feeCap) > 0) {
            return new CreditSuggestionResponse("REJECT", "Pricing Error: Processing Fee exceeds internal 1% cap.");
        }

        // 5. EXIT TERMS: Cooling-off & Prepayment
        // No prepayment charges allowed on floating-rate loans from Jan 1, 2026.
        if (request.getComplianceDataObject().getCoolingOffDays() < MIN_COOLING_OFF_DAYS) {
            return new CreditSuggestionResponse("REJECT", "Compliance Error: Mandatory 3-day Cooling-off period not satisfied.");
        }

        // 6. RISK SIGNALS: Bureau & Field Verification
        if (request.getIndebtednessDataObject().getDefaultInLast12Months() || request.getBorrowerDataObject().getNegativeListMatch()) {
            return new CreditSuggestionResponse("REJECT", "High Risk: Default history or Negative List match found.");
        }

        if (!request.getVerificationDataObject().getGeoTagMatch()) {
            return new CreditSuggestionResponse("REFER", "Verification Required: Geo-tag mismatch for primary residence.");
        }
        if ((request.getIndebtednessDataObject().getOutstandingPrincipal() + (request.getLoanDataObject().getLoanAmount().longValue())) > 200000) {
            return new CreditSuggestionResponse("REJECT", "Total Outstanding Amount (Including loan amount) should not be more than 2 lakh");
        }
        if (request.getIndebtednessDataObject().getActiveMfiLoanCount() > 2) {
            return new CreditSuggestionResponse("REJECT", "Number of active MFI Accounts should not be more than 3 ");

        }
        if (request.getComplianceDataObject().getPrepaymentPenalty() > 0) {
            return new CreditSuggestionResponse("REJECT", "Pre-Payment Penalty should be Zero");
        }
        if (request.getComplianceDataObject().getApr() == null) {
            return new CreditSuggestionResponse("REJECT", "APR should be written in KFS");
        }
        if (!(request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("WEEKLY")
                || request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("FORTNIGHTLY")
                || request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("MONTHLY"))) {
            return new CreditSuggestionResponse("REJECT", "Repayment Frequency should be Weekly, Fortnightly or Monthly");
        }

        StringBuilder auditReport = new StringBuilder();
        auditReport.append("VERIFIED_APPROVE: ");
        auditReport.append("[ELIGIBILITY] Annual Household Income ₹").append(request.getHouseholdDataObject().getAnnualHouseHoldIncome()).append(" (Limit: ₹3L). ");
        auditReport.append("[CAPACITY] FOIR validated at ").append(estimatedFoir).append("% (Limit: 50%). ");
        auditReport.append("[INDEBTEDNESS] Total exposure ₹").append(request.getIndebtednessDataObject().getOutstandingPrincipal() + request.getLoanDataObject().getLoanAmount().longValue()).append(" across ").append(request.getIndebtednessDataObject().getActiveMfiLoanCount() + 1).append(" lenders is within RBI/SRO 2026 limits. ");
        auditReport.append("[TRANSPARENCY] KFS accepted with APR disclosure; Processing Fee within 1% cap. ");
        auditReport.append("[PRODUCT] Repayment frequency set to ").append(request.getLoanDataObject().getRepaymentFrequency()).append(" on a collateral-free basis. ");
        auditReport.append("[RISK] No defaults in 12 months, No Related Party conflicts, and Geo-tag verified. ");
        auditReport.append("[TERMS] 0% Pre-payment penalty and ").append(request.getComplianceDataObject().getCoolingOffDays()).append("-day Cooling-off period compliant.");

        return new CreditSuggestionResponse("APPROVE", auditReport.toString());
    }
    private double calculateEmi(double p, double annualRate, int n) {
        double r = (annualRate / 12) / 100;
        return (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
    }
}

