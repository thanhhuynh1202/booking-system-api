package com.thanhhn.bookingsystem.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequest {
    @NotBlank
    String name;
    @NotNull
    String type;
    @NotNull
    @Min(1)
    Integer capacity;
    @NotBlank
    String description;
    @DecimalMin("0.0")
    BigDecimal price;
    @NotBlank
    String thumbnail;
    @NotEmpty
    List<String> images;
}