package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CountryBorderDTO {
    private UUID id;
    private UUID countryId;
    private UUID borderCountryId;
    private Double borderLength;
}