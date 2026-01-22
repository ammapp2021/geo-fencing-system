package com.example.geo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_locations")
public class UserLocation {

    @Id
    private Long userId;

    @Column(columnDefinition = "geometry(POINT,4326)")
    private Object location;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public UserLocation() {}

    @PrePersist
    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Object getLocation() {
        return location;
    }

    public void setLocation(Object location) {
        this.location = location;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
