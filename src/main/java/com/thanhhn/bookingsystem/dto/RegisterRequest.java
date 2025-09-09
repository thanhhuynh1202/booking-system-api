package com.thanhhn.bookingsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @NotBlank
    String username;
    @NotBlank
    String password;
    @NotBlank
    @Email
    String email;
    @NotBlank
    @JsonProperty("full_name")
    String fullName;
    @NotBlank
    String phone;
}
