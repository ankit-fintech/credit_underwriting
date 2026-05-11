package com.ankitbharadwaj.creditunderwriting.dto;

public class Verification {
    private Boolean isAddressVerified;
    private Boolean isOvdVerified; // officially valid document
    private String fieldVisitRemarks;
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
