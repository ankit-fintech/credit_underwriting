package com.ankitbharadwaj.creditunderwriting.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Verification {
    @NotNull(message = "Address verification status is required")
    @AssertTrue(message = "Address must be verified to proceed")
    private Boolean isAddressVerified;

    @NotNull(message = "OVD verification status is required")
    @AssertTrue(message = "Officially Valid Document (OVD) must be verified to proceed")
    private Boolean isOvdVerified;

    @Size(max = 500, message = "Field visit remarks cannot exceed 500 characters")
    private String fieldVisitRemarks;

    @NotNull(message = "Geo-tag match status is required")
    private Boolean geoTagMatch;

    public Verification() {
    }

    public Verification(Boolean isAddressVerified, Boolean isOvdVerified, String fieldVisitRemarks, Boolean geoTagMatch) {
        this.isAddressVerified = isAddressVerified;
        this.isOvdVerified = isOvdVerified;
        this.fieldVisitRemarks = fieldVisitRemarks;
        this.geoTagMatch = geoTagMatch;
    }

    public Boolean getAddressVerified() {
        return isAddressVerified;
    }

    public Boolean getOvdVerified() {
        return isOvdVerified;
    }

    public String getFieldVisitRemarks() {
        return fieldVisitRemarks;
    }

    public Boolean getGeoTagMatch() {
        return geoTagMatch;
    }
}
