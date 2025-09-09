package com.thanhhn.bookingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {
    private String code;
    private String name;
    private String type;
    private Integer capacity;
    private String thumbnail;
    private List<String> images;
    private String description;
    private BigDecimal price;
    private boolean available;
}