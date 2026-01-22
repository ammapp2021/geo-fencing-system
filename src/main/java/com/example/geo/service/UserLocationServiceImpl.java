package com.example.geo.service;

import com.example.geo.dto.UserFenceStatusDTO;
import com.example.geo.dto.UserLocationDTO;
import com.example.geo.model.UserLocation;
import com.example.geo.repository.GeoFenceRepository;
import com.example.geo.repository.UserLocationRepository;
import com.example.geo.service.UserLocationService;
import org.locationtech.jts.io.WKTReader;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserLocationServiceImpl implements UserLocationService {

    private final UserLocationRepository userRepository;
    private final GeoFenceRepository fenceRepository;

    public UserLocationServiceImpl(UserLocationRepository userRepository,
                                   GeoFenceRepository fenceRepository) {
        this.userRepository = userRepository;
        this.fenceRepository = fenceRepository;
    }

    @Override
    public UserLocation save(UserLocationDTO dto) {

        try {

            new WKTReader().read(dto.getLocation());
            userRepository.insertLocation(dto.getUserId(), dto.getLocation());
            return null;

        } catch (Exception e) {
            throw new RuntimeException("Invalid POINT WKT format");
        }
    }

    /*@Override
    public List<UserLocation> getAll() {
        return userRepository.findAll();
    }

    @Override
    public UserLocation getByUserId(Long userId) {
        return userRepository.findById(userId).orElse(null);
    }*/

    @Override
    public UserFenceStatusDTO checkInsideFence(Long userId, Long fenceId) {

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("UserId does not exist");
        }
        if (!fenceRepository.existsById(fenceId)) {
            throw new RuntimeException("FenceId does not exist");
        }
        //if (!userRepository.existsById(userId)&&!fenceRepository.existsById(fenceId)) {
          //  throw new RuntimeException("UserId and fenceId does not exist");
        //}

        Boolean inside = userRepository.isUserInsideFence(userId, fenceId);
        return new UserFenceStatusDTO(userId, inside != null && inside);
    }
}
