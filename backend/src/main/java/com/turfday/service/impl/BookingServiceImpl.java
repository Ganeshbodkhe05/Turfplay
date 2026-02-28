package com.turfday.service.impl;

import com.turfday.dto.BookingDtos;
import com.turfday.entity.Booking;
import com.turfday.entity.Turf;
import com.turfday.enums.BookingStatus;
import com.turfday.enums.PaymentStatus;
import com.turfday.repository.BookingRepository;
import com.turfday.repository.TurfRepository;
import com.turfday.service.BookingService;
import com.turfday.util.SlotGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final TurfRepository turfRepository;

    @Override
    public Booking createBooking(Long userId, BookingDtos.BookingRequest request) {
        Turf turf = turfRepository.findById(request.turfId()).orElseThrow();
        List<String> allowedSlots = SlotGenerator.hourlySlots(turf.getOpenTime(), turf.getCloseTime());
        if (!allowedSlots.contains(request.timeSlot())) {
            throw new IllegalArgumentException("Invalid slot");
        }
        Booking booking = Booking.builder()
                .userId(userId)
                .turfId(request.turfId())
                .date(request.date())
                .timeSlot(request.timeSlot())
                .status(BookingStatus.PENDING)
                .paymentMode(request.paymentMode())
                .paymentStatus(request.paymentMode().name().equals("PAY_AT_TURF") ? PaymentStatus.UNPAID : PaymentStatus.PAID)
                .build();
        try {
            return bookingRepository.save(booking);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("Slot already booked");
        }
    }

    @Override
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
}
