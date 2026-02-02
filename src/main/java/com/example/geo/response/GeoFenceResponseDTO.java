package com.example.geo.response;

public class GeoFenceResponseDTO {

    private Long id;
    private String name;
    private String fence; // WKT

    public GeoFenceResponseDTO(Long id, String name, String fence) {
        this.id = id;
        this.name = name;
        this.fence = fence;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFence() {
        return fence;
    }
}
