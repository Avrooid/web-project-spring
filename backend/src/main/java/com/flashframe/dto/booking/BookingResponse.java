package com.flashframe.dto.booking;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record BookingResponse(
        Long id,
        Long serviceId,
        String serviceName,
        String clientName,
        String phone,
        String email,
        LocalDate bookingDate,
        String comment,
        String status,
        LocalDateTime createdAt
) {
}
