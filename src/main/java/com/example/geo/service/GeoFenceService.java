package com.example.geo.service;

import com.example.geo.dto.GeoFenceRequestDTO;
import com.example.geo.model.GeoFence;
import com.example.geo.response.GeoFenceResponseDTO;

import java.util.List;

public interface GeoFenceService {
    GeoFence createFence(GeoFenceRequestDTO dto);
    List<GeoFenceResponseDTO> getAll();

    GeoFenceResponseDTO getById(Long id);
    void deleteById(Long id);
}

