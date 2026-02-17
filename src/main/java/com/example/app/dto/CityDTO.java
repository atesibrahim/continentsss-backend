package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CityDTO {
    private UUID id;
    private String name;
    private UUID countryId;
    private Long population;
    private Double latitude;
    private Double longitude;
}