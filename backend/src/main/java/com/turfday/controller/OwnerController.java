package com.turfday.controller;

import com.turfday.dto.TurfDtos;
import com.turfday.entity.Booking;
import com.turfday.entity.Turf;
import com.turfday.repository.BookingRepository;
import com.turfday.repository.TurfRepository;
import com.turfday.repository.UserRepository;
import com.turfday.service.TurfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/owner")
@RequiredArgsConstructor
@PreAuthorize("hasRole('OWNER')")
public class OwnerController {

    private final TurfService turfService;
    private final TurfRepository turfRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    @PostMapping("/turf")
    public Turf create(@RequestBody @Valid TurfDtos.TurfRequest request, Principal principal) {
        Long ownerId = userRepository.findByUsername(principal.getName()).orElseThrow().getId();
        return turfService.createOwnerTurf(ownerId, request);
    }

    @PutMapping("/turf/{id}")
    public Turf update(@PathVariable Long id, @RequestBody @Valid TurfDtos.TurfRequest request) {
        return turfService.updateTurf(id, request);
    }

    @DeleteMapping("/turf/{id}")
    public void delete(@PathVariable Long id) {
        turfRepository.deleteById(id);
    }

    @GetMapping("/bookings")
    public List<Booking> ownerBookings(Principal principal) {
        Long ownerId = userRepository.findByUsername(principal.getName()).orElseThrow().getId();
        List<Long> turfIds = turfRepository.findByOwnerId(ownerId).stream().map(Turf::getId).toList();
        return bookingRepository.findByTurfIdIn(turfIds);
    }
}
