package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class CityAttributeDTO {
    private UUID id;
    private UUID cityId;
    private String attributeKey;
    private String attributeValue;
}