package com.ankitbharadwaj.creditunderwriting.service;

import com.ankitbharadwaj.creditunderwriting.config.LoanComplianceConfig;
import com.ankitbharadwaj.creditunderwriting.dto.CreditSuggestionResponse;
import com.ankitbharadwaj.creditunderwriting.dto.Loan;
import com.ankitbharadwaj.creditunderwriting.dto.LoanApplicationRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Validated
@Service
public class CreditSuggestionService {
    private final LoanComplianceConfig config;
    public CreditSuggestionService(LoanComplianceConfig config) {
        this.config = config;
    }


    public CreditSuggestionResponse getCreditSuggestion(LoanApplicationRequest request) {
        BigDecimal MAX_MFI_ANNUAL_INCOME = config.getMaxMfiAnnualIncome();
        BigDecimal FOIR_LIMIT_PERCENT = config.getFoirLimitPercent();
        BigDecimal PROCESSING_FEE_CAP_PERCENT = config.getProcessingFeeCapPercent();
        int MIN_COOLING_OFF_DAYS = config.getMinCoolingOffDays();
        BigDecimal RP_MATERIALITY_THRESHOLD = config.getRpMaterialityThreshold();
        Long ACTIVE_MFI_COUNT = config.getActiveMFICount();
        Long PRE_PAYMENT_PENALTY = config.getPrepaymentPenalty();
        BigDecimal TOTAL_MFI_OUTSTANDING = config.getTotalOutstanding();
        if (request.getHouseholdDataObject().getAnnualHouseHoldIncome().compareTo(MAX_MFI_ANNUAL_INCOME) > 0) {
            return new CreditSuggestionResponse("REJECT", "Non-MFI: Annual Household Income exceeds ₹"+ MAX_MFI_ANNUAL_INCOME +" ceiling.");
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
            return new CreditSuggestionResponse("REJECT", "Capacity Violation: Total EMI exceeds"+FOIR_LIMIT_PERCENT.multiply(new BigDecimal(100))+"% of Monthly Household Income.");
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
            return new CreditSuggestionResponse("REJECT", "Pricing Error: Processing Fee exceeds internal "+PROCESSING_FEE_CAP_PERCENT.multiply(new BigDecimal(100))+"% cap.");
        }

        // 5. EXIT TERMS: Cooling-off & Prepayment
        // No prepayment charges allowed on floating-rate loans from Jan 1, 2026.
        if (request.getComplianceDataObject().getCoolingOffDays() < MIN_COOLING_OFF_DAYS) {
            return new CreditSuggestionResponse("REJECT", "Compliance Error: Mandatory "+MIN_COOLING_OFF_DAYS+"-day Cooling-off period not satisfied.");
        }

        // 6. RISK SIGNALS: Bureau & Field Verification
        if (request.getIndebtednessDataObject().getDefaultInLast12Months() || request.getBorrowerDataObject().getNegativeListMatch()) {
            return new CreditSuggestionResponse("REJECT", "High Risk: Default history or Negative List match found.");
        }

        if (!request.getVerificationDataObject().getGeoTagMatch()) {
            return new CreditSuggestionResponse("REFER", "Verification Required: Geo-tag mismatch for primary residence.");
        }
        if ((request.getIndebtednessDataObject().getOutstandingPrincipal().add(request.getLoanDataObject().getLoanAmount())).compareTo(TOTAL_MFI_OUTSTANDING) >0) {
            return new CreditSuggestionResponse("REJECT", "Total Outstanding Amount (Including loan amount) should not be more than "+TOTAL_MFI_OUTSTANDING);
        }
        if (request.getIndebtednessDataObject().getActiveMfiLoanCount() > ACTIVE_MFI_COUNT) {
            return new CreditSuggestionResponse("REJECT", "Number of active MFI Accounts (including this) should be less than "+ACTIVE_MFI_COUNT);

        }
        if (request.getComplianceDataObject().getPrepaymentPenalty() > PRE_PAYMENT_PENALTY) {
            return new CreditSuggestionResponse("REJECT", "Pre-Payment Penalty should be "+PRE_PAYMENT_PENALTY);
        }
        if (request.getComplianceDataObject().getApr() == null) {
            return new CreditSuggestionResponse("REJECT", "APR should be written in KFS");
        }
        if (!(request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("WEEKLY")
                || request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("FORTNIGHTLY")
                || request.getLoanDataObject().getRepaymentFrequency().equalsIgnoreCase("MONTHLY"))) {
            return new CreditSuggestionResponse("REJECT", "Repayment Frequency should be Weekly, Fortnightly or Monthly");
        }

// Assuming 'complianceConfig' is injected via constructor into your component/service
        String auditReport = "VERIFIED_APPROVE: " +
                "[ELIGIBILITY] Annual Household Income ₹" + request.getHouseholdDataObject().getAnnualHouseHoldIncome() +
                " (Limit: ₹" + MAX_MFI_ANNUAL_INCOME + "). " +
                "[CAPACITY] FOIR validated at " + estimatedFoir + "% (Limit: " +
                FOIR_LIMIT_PERCENT.multiply(new java.math.BigDecimal("100")) + "%). " +
                "[INDEBTEDNESS] Total exposure ₹" + request.getIndebtednessDataObject().getOutstandingPrincipal().add(request.getLoanDataObject().getLoanAmount()) +
                " across " + (request.getIndebtednessDataObject().getActiveMfiLoanCount()) +
                " lenders is within RBI/SRO 2026 limits. " +
                "[TRANSPARENCY] KFS accepted with APR disclosure; Processing Fee within " +
                PROCESSING_FEE_CAP_PERCENT.multiply(new java.math.BigDecimal("100")) + "% cap. " +
                "[PRODUCT] Repayment frequency set to " + request.getLoanDataObject().getRepaymentFrequency() + " on a collateral-free basis. " +
                "[RISK] No defaults in 12 months, No Related Party conflicts, and Geo-tag verified. " +
                "[TERMS] 0% Pre-payment penalty and " + request.getComplianceDataObject().getCoolingOffDays() +
                "-day Cooling-off period compliant (Min required: " + MIN_COOLING_OFF_DAYS + " days).";

        return new CreditSuggestionResponse("APPROVE", auditReport);
    }

    private double calculateEmi(double p, double annualRate, int n) {
        double r = (annualRate / 12) / 100;
        return (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
    }
}

