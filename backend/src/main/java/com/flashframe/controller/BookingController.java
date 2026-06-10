package com.flashframe.controller;

import com.flashframe.dto.booking.BookingRequest;
import com.flashframe.dto.booking.BookingResponse;
import com.flashframe.dto.common.ApiMessageResponse;
import com.flashframe.service.BookingService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiMessageResponse create(@Valid @RequestBody BookingRequest request) {
        bookingService.create(request);
        return new ApiMessageResponse("Заявка успешно отправлена");
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<BookingResponse> findAll() {
        return bookingService.findAll();
    }
}
