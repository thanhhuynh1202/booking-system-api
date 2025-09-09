package com.thanhhn.bookingsystem.controller;

import com.thanhhn.bookingsystem.dto.BookingRequest;
import com.thanhhn.bookingsystem.dto.BookingResponse;
import com.thanhhn.bookingsystem.dto.DataResponse;
import com.thanhhn.bookingsystem.service.BookingService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Booking")
@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<DataResponse<BookingResponse>> bookRoom(@RequestBody @Valid BookingRequest request) {
        return ResponseEntity.ok(DataResponse.ok("Successfully booked room", bookingService.bookRoom(request)));
    }

    @PutMapping("/{bookingId}/confirm")
    public ResponseEntity<DataResponse<BookingResponse>> confirmBooking(@PathVariable("bookingId") Long bookingId) {
        return ResponseEntity.ok(DataResponse.ok("Successfully confirmed booking", bookingService.confirmBooking(bookingId)));
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<DataResponse<BookingResponse>> cancelBooking(@PathVariable("bookingId") Long bookingId) {
        return ResponseEntity.ok(DataResponse.ok("Successfully cancelled booking", bookingService.cancelBooking(bookingId)));
    }
}
