package com.turfday.repository;

import com.turfday.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByTurfIdIn(List<Long> turfIds);
    boolean existsByTurfIdAndDateAndTimeSlot(Long turfId, LocalDate date, String timeSlot);
}
