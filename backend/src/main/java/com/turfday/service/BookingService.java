package com.turfday.service;

import com.turfday.dto.BookingDtos;
import com.turfday.entity.Booking;

import java.util.List;

public interface BookingService {
    Booking createBooking(Long userId, BookingDtos.BookingRequest request);
    List<Booking> getUserBookings(Long userId);
}
