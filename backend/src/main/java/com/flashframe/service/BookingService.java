package com.flashframe.service;

import com.flashframe.dto.booking.BookingRequest;
import com.flashframe.dto.booking.BookingResponse;
import com.flashframe.entity.Booking;
import com.flashframe.entity.BookingStatus;
import com.flashframe.entity.ServiceEntity;
import com.flashframe.repository.BookingRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ServiceCatalogService serviceCatalogService;

    public void create(BookingRequest request) {
        ServiceEntity service = serviceCatalogService.findEntityById(request.serviceId());

        Booking booking = Booking.builder()
                .serviceId(service.getId())
                .serviceName(service.getTitle())
                .clientName(request.name().trim())
                .phone(request.phone().trim())
                .email(request.email().trim().toLowerCase())
                .bookingDate(request.date())
                .comment(request.comment() == null ? null : request.comment().trim())
                .status(BookingStatus.NEW)
                .build();

        bookingRepository.save(booking);
    }

    public List<BookingResponse> findAll() {
        return bookingRepository.findAllByOrderByBookingDateAscCreatedAtDesc().stream()
                .map(booking -> new BookingResponse(
                        booking.getId(),
                        booking.getServiceId(),
                        booking.getServiceName(),
                        booking.getClientName(),
                        booking.getPhone(),
                        booking.getEmail(),
                        booking.getBookingDate(),
                        booking.getComment(),
                        booking.getStatus().name(),
                        booking.getCreatedAt()
                ))
                .toList();
    }
}
