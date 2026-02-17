package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CountryStatisticDTO {
    private UUID id;
    private UUID countryId;
    private String statisticKey;
    private String statisticValue;
    private String unit;
}