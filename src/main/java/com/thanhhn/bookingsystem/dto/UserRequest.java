package com.thanhhn.bookingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    String username;
    String password;
    @Email
    String email;
    @JsonProperty("full_name")
    String fullName;
    String phone;
}
