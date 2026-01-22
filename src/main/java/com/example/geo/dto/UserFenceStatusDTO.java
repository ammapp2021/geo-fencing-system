package com.example.geo.dto;

public class UserFenceStatusDTO {

    private Long userId;
    private Boolean insideFence;

    public UserFenceStatusDTO(Long userId, Boolean insideFence) {
        this.userId = userId;
        this.insideFence = insideFence;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Boolean getInsideFence() {
        return insideFence;
    }

    public void setInsideFence(Boolean insideFence) {
        this.insideFence = insideFence;
    }
}
