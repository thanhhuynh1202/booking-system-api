package com.thanhhn.bookingsystem.service;

import com.thanhhn.bookingsystem.dto.BookingRequest;
import com.thanhhn.bookingsystem.dto.BookingResponse;

public interface BookingService {

    BookingResponse bookRoom(BookingRequest request);

    BookingResponse confirmBooking(Long bookingId);

    BookingResponse cancelBooking(Long bookingId);
}
