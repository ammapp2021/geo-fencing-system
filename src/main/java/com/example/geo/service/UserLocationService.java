package com.example.geo.service;

import com.example.geo.dto.UserFenceStatusDTO;
import com.example.geo.dto.UserLocationDTO;
import com.example.geo.model.UserLocation;

import java.util.List;

public interface UserLocationService {

    UserLocation save(UserLocationDTO dto) throws Exception;

    //List<UserLocation> getAll();

    //UserLocation getByUserId(Long userId);
    UserFenceStatusDTO checkInsideFence(Long userId, Long fenceId);



}
