package com.flashframe.repository;

import com.flashframe.entity.Booking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByOrderByBookingDateAscCreatedAtDesc();
}
