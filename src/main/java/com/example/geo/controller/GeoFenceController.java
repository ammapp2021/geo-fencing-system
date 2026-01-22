package com.example.geo.controller;

import com.example.geo.dto.GeoFenceRequestDTO;
import com.example.geo.model.GeoFence;
import com.example.geo.service.GeoFenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fences")
public class GeoFenceController {

    private final GeoFenceService service;

    public GeoFenceController(GeoFenceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> createFence(@RequestBody GeoFenceRequestDTO dto) {
        try {
            GeoFence fence = service.createFence(dto);
            return ResponseEntity.ok(fence);
        } catch (Exception e) {

            return ResponseEntity.ok(e.getMessage());
        }
    }
}
