package com.thanhhn.bookingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    @NotBlank
    @JsonProperty("room_code")
    String roomCode;
    @NotBlank
    @JsonProperty("customer_full_name")
    String customerFullName;
    @NotBlank
    @JsonProperty("customer_email")
    String customerEmail;
    @NotBlank
    @JsonProperty("customer_phone")
    String customerPhone;
    @NotNull
    @JsonProperty("check_in_date")
    LocalDateTime checkInDate;
    @NotNull
    @JsonProperty("check_out_date")
    LocalDateTime checkOutDate;
}
