package com.ankitbharadwaj.creditunderwriting.dto;


public class GroupDetails {
    private String groupReputationScore;
    private Boolean isCenterMeetingRegular;
    private String groupId;
    private Boolean isJlgMember;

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

