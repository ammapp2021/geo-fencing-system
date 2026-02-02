package com.example.geo.response;

public class UserLocationResponseDTO {

    private Long userId;
    private String location; // WKT

    public UserLocationResponseDTO(Long userId, String location) {
        this.userId = userId;
        this.location = location;
    }

    public Long getUserId() {
        return userId;
    }

    public String getLocation() {
        return location;
    }
}
