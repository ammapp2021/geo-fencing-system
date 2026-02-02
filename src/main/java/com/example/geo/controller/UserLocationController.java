package com.example.geo.controller;

import com.example.geo.dto.UserFenceStatusDTO;
import com.example.geo.dto.UserLocationDTO;
import com.example.geo.service.UserLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/location")
public class UserLocationController {

    private final UserLocationService service;

    public UserLocationController(UserLocationService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<Object> add(@RequestBody UserLocationDTO dto) {
        try {
            return ResponseEntity.ok(service.save(dto));
        } catch (Exception e) {

            return ResponseEntity.ok(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getById(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getByUserId(userId));
    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> delete(@PathVariable Long userId) {
        try {
            service.deleteByUserId(userId);
            return ResponseEntity.ok("User location deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/check/{userId}/{fenceId}")
    public ResponseEntity<Object> checkInside(@PathVariable Long userId, @PathVariable Long fenceId) {
        try {
            UserFenceStatusDTO status = service.checkInsideFence(userId, fenceId);
            return ResponseEntity.ok(status);
        } catch (RuntimeException e) {

            return ResponseEntity.ok(e.getMessage());
        }
    }
}