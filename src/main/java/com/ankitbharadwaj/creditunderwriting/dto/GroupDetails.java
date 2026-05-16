package com.ankitbharadwaj.creditunderwriting.dto;


import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class GroupDetails {
    @NotBlank(message = "Group reputation score cannot be blank")
    @Pattern(regexp = "^[0-9]+$", message = "Reputation score must be a valid number")
    private String groupReputationScore;

    @NotNull(message = "Center meeting regularity status is required")
    private Boolean isCenterMeetingRegular;

    @NotBlank(message = "Group ID cannot be blank")
    private String groupId;

    @NotNull(message = "JLG member status is required")
    @AssertTrue(message = "The member must be a valid JLG member")
    private Boolean isJlgMember;

    public GroupDetails() {
    }

    public GroupDetails(String groupReputationScore, Boolean isCenterMeetingRegular, String groupId, Boolean isJlgMember) {
        this.groupReputationScore = groupReputationScore;
        this.isCenterMeetingRegular = isCenterMeetingRegular;
        this.groupId = groupId;
        this.isJlgMember = isJlgMember;
    }

    public String getGroupReputationScore() {
        return groupReputationScore;
    }

    public Boolean getCenterMeetingRegular() {
        return isCenterMeetingRegular;
    }

    public String getGroupId() {
        return groupId;
    }

    public Boolean getJlgMember() {
        return isJlgMember;
    }
}

