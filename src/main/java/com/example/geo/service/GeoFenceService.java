package com.example.geo.service;

import com.example.geo.dto.GeoFenceRequestDTO;
import com.example.geo.model.GeoFence;

public interface GeoFenceService {
    GeoFence createFence(GeoFenceRequestDTO dto);
}
