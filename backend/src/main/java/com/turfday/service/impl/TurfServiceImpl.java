package com.turfday.service.impl;

import com.turfday.dto.TurfDtos;
import com.turfday.entity.Turf;
import com.turfday.enums.ApprovalStatus;
import com.turfday.enums.TurfStatus;
import com.turfday.repository.TurfRepository;
import com.turfday.service.TurfService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TurfServiceImpl implements TurfService {

    private final TurfRepository turfRepository;

    @Override
    public Turf createOwnerTurf(Long ownerId, TurfDtos.TurfRequest req) {
        Turf turf = Turf.builder()
                .ownerId(ownerId)
                .name(req.name())
                .sportType(req.sportType())
                .location(req.location())
                .latitude(req.latitude())
                .longitude(req.longitude())
                .priceInINR(req.priceInINR())
                .features(req.features())
                .images(req.images())
                .approvalStatus(ApprovalStatus.PENDING)
                .status(TurfStatus.ACTIVE)
                .openTime(req.openTime())
                .closeTime(req.closeTime())
                .build();
        return turfRepository.save(turf);
    }

    @Override
    public Turf updateTurf(Long turfId, TurfDtos.TurfRequest req) {
        Turf turf = turfRepository.findById(turfId).orElseThrow();
        turf.setName(req.name());
        turf.setSportType(req.sportType());
        turf.setLocation(req.location());
        turf.setLatitude(req.latitude());
        turf.setLongitude(req.longitude());
        turf.setPriceInINR(req.priceInINR());
        turf.setFeatures(req.features());
        turf.setImages(req.images());
        turf.setOpenTime(req.openTime());
        turf.setCloseTime(req.closeTime());
        return turfRepository.save(turf);
    }

    @Override
    public List<Turf> getAll() {
        return turfRepository.findAll();
    }

    @Override
    public List<Turf> getNearby(Double lat, Double lng) {
        return turfRepository.findByApprovalStatus(ApprovalStatus.APPROVED)
                .stream()
                .sorted(Comparator.comparingDouble(t -> Math.pow(t.getLatitude() - lat, 2) + Math.pow(t.getLongitude() - lng, 2)))
                .toList();
    }
}
