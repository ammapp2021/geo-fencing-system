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
    @GetMapping("/fenceall")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok("Fence deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
