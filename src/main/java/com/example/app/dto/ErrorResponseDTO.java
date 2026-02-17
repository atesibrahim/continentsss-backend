package com.example.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class ErrorResponseDTO {
    private String message;
    private String errorCode;
    private int statusCode;
}