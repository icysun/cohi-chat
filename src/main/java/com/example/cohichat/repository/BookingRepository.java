package com.example.cohichat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findBookingsByUserOrderByStartedAtDesc(Long userId, Pageable pageable);
    List<Booking> findGuestBookingsByUser(Long userId, Pageable pageable);
    List<Booking> findHostBookingsByUser(Long userId, Pageable pageable);
}
