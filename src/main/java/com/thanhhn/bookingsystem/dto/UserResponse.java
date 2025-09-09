package com.thanhhn.bookingsystem.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

//@Value
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    String username;
    String email;
    @JsonProperty("full_name")
    String fullName;
    String phone;
}
