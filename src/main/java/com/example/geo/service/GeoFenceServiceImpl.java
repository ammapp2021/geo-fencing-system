package com.example.geo.service;

import com.example.geo.dto.GeoFenceRequestDTO;
import com.example.geo.repository.GeoFenceRepository;
import org.locationtech.jts.io.WKTReader;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class GeoFenceServiceImpl implements GeoFenceService {

    private final GeoFenceRepository repository;

    public GeoFenceServiceImpl(GeoFenceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public com.example.geo.model.GeoFence createFence(GeoFenceRequestDTO dto) {

        try {

            new WKTReader().read(dto.getFence());

            repository.insertFence(dto.getName(), dto.getFence());
            return null;

        } catch (Exception e) {
            throw new RuntimeException("Invalid POLYGON WKT format");
        }
    }
}
