package com.example.geo.service;

import com.example.geo.dto.GeoFenceRequestDTO;
import com.example.geo.repository.GeoFenceRepository;
import com.example.geo.response.GeoFenceResponseDTO;
import org.locationtech.jts.io.WKTReader;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;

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

    @Override
    public List<GeoFenceResponseDTO> getAll() {
        return repository.findAllAsText()
                .stream()
                .map(r -> new GeoFenceResponseDTO(
                        ((Number) r[0]).longValue(),
                        (String) r[1],
                        (String) r[2]
                ))
                .toList();
    }
    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("FenceId does not exist");
        }
        repository.deleteById(id);
    }
    @Override
    public GeoFenceResponseDTO getById(Long id) {
        Object r = repository.findByIdAsText(id);
        if (r == null) return null;

        Object[] row = (Object[]) r;
        return new GeoFenceResponseDTO(
                ((Number) row[0]).longValue(),
                (String) row[1],
                (String) row[2]
        );
    }
}
