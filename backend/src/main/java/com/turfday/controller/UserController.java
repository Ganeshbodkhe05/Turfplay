package com.turfday.controller;

import com.turfday.dto.BookingDtos;
import com.turfday.entity.Booking;
import com.turfday.entity.Turf;
import com.turfday.repository.UserRepository;
import com.turfday.service.BookingService;
import com.turfday.service.TurfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final TurfService turfService;
    private final BookingService bookingService;
    private final UserRepository userRepository;

    @GetMapping("/turfs")
    public List<Turf> allTurfs() {
        return turfService.getAll();
    }

    @GetMapping("/turfs/nearby")
    public List<Turf> nearby(@RequestParam Double lat, @RequestParam Double lng) {
        return turfService.getNearby(lat, lng);
    }

    @PostMapping("/bookings")
    @PreAuthorize("hasRole('USER')")
    public Booking book(@RequestBody @Valid BookingDtos.BookingRequest request, Principal principal) {
        Long userId = userRepository.findByUsername(principal.getName()).orElseThrow().getId();
        return bookingService.createBooking(userId, request);
    }

    @GetMapping("/bookings/user")
    @PreAuthorize("hasRole('USER')")
    public List<Booking> myBookings(Principal principal) {
        Long userId = userRepository.findByUsername(principal.getName()).orElseThrow().getId();
        return bookingService.getUserBookings(userId);
    }
}
