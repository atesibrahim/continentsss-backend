package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CountryLanguageDTO {
    private UUID id;
    private UUID countryId;
    private String languageCode;
    private String languageName;
    private Boolean isOfficial;
}