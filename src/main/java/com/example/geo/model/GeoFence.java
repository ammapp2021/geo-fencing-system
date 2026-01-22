package com.example.geo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "geo_fences")
public class GeoFence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "geometry(POLYGON,4326)")
    private Object fence;

    public GeoFence() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object getFence() {
        return fence;
    }

    public void setFence(Object fence) {
        this.fence = fence;
    }
}
