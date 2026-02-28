package com.turfday.controller;

import com.turfday.dto.TurfDtos;
import com.turfday.entity.Booking;
import com.turfday.entity.Turf;
import com.turfday.entity.User;
import com.turfday.enums.ApprovalStatus;
import com.turfday.enums.Role;
import com.turfday.enums.TurfStatus;
import com.turfday.enums.UserStatus;
import com.turfday.repository.BookingRepository;
import com.turfday.repository.TurfRepository;
import com.turfday.repository.UserRepository;
import com.turfday.service.TurfService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final UserRepository userRepository;
    private final TurfRepository turfRepository;
    private final BookingRepository bookingRepository;
    private final TurfService turfService;

    @GetMapping("/users")
    public List<User> allUsers() { return userRepository.findAll(); }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) { userRepository.deleteById(id); }

    @PutMapping("/users/{id}/block")
    public User blockUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus(user.getStatus() == UserStatus.ACTIVE ? UserStatus.BLOCKED : UserStatus.ACTIVE);
        return userRepository.save(user);
    }

    @GetMapping("/turfs")
    public List<Turf> allTurfs() { return turfRepository.findAll(); }

    @PostMapping("/turf")
    public Turf addTurf(@RequestBody @Valid TurfDtos.TurfRequest req) {
        return turfService.createOwnerTurf(0L, req);
    }

    @PutMapping("/turf/{id}")
    public Turf editTurf(@PathVariable Long id, @RequestBody @Valid TurfDtos.TurfRequest req) {
        return turfService.updateTurf(id, req);
    }

    @DeleteMapping("/turf/{id}")
    public void deleteTurf(@PathVariable Long id) { turfRepository.deleteById(id); }

    @PutMapping("/turf/{id}/approve")
    public Turf approveTurf(@PathVariable Long id) {
        Turf turf = turfRepository.findById(id).orElseThrow();
        turf.setApprovalStatus(ApprovalStatus.APPROVED);
        turf.setStatus(TurfStatus.ACTIVE);
        return turfRepository.save(turf);
    }

    @PutMapping("/turf/{id}/reject")
    public Turf rejectTurf(@PathVariable Long id, @RequestParam(defaultValue = "Not specified") String reason) {
        Turf turf = turfRepository.findById(id).orElseThrow();
        turf.setApprovalStatus(ApprovalStatus.REJECTED);
        turf.setStatus(TurfStatus.SUSPENDED);
        return turfRepository.save(turf);
    }

    @GetMapping("/bookings")
    public List<Booking> allBookings() { return bookingRepository.findAll(); }

    @GetMapping("/dashboard")
    public Object dashboard() {
        var totalRevenue = bookingRepository.findAll().stream()
                .filter(b -> b.getPaymentStatus().name().equals("PAID"))
                .count();
        return java.util.Map.of(
                "totalUsers", userRepository.findByRole(Role.USER).size(),
                "totalOwners", userRepository.findByRole(Role.OWNER).size(),
                "totalTurfs", turfRepository.count(),
                "totalBookings", bookingRepository.count(),
                "totalRevenueInINR", totalRevenue
        );
    }
}
