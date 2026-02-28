package com.turfday.service;

import com.turfday.dto.TurfDtos;
import com.turfday.entity.Turf;

import java.util.List;

public interface TurfService {
    Turf createOwnerTurf(Long ownerId, TurfDtos.TurfRequest request);
    Turf updateTurf(Long turfId, TurfDtos.TurfRequest request);
    List<Turf> getAll();
    List<Turf> getNearby(Double lat, Double lng);
}
