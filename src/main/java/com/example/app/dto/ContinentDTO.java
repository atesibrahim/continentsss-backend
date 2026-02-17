package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class ContinentDTO {
    private UUID id;
    private String code;
    private String name;
    private Long population;
    private Double area;
}