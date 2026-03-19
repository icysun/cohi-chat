package com.example.cohichat.service;

import com.example.cohichat.domain.Booking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    public Page<Booking> getAllMyBookings(Long userId, Pageable pageable) {
        return bookingRepository.findBookingsByUserOrderByStartedAtDesc(userId, pageable);
    }

    public Page<Booking> getGuestBookings(Long userId, Pageable pageable) {
        return bookingRepository.findGuestBookingsByUser(userId, pageable);
    }

    public Page<Booking> getHostBookings(Long userId, Pageable pageable) {
        return bookingRepository.findHostBookingsByUser(userId, pageable);
    }
}
