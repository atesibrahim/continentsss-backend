package com.example.app.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class UserFavoriteDTO {
    private UUID id;
    private UUID userId;
    private UUID countryId;
    private String favoriteType;
}