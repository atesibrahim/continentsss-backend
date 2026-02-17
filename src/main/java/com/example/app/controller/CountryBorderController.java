package com.example.app.controller;

import com.example.app.dto.CountryBorderDTO;
import com.example.app.service.CountryBorderService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class CountryBorderController {
    private final CountryBorderService countryBorderService;

    @GetMapping
    public ResponseEntity<List<CountryBorderDTO>> getAllBorders() {
        List<CountryBorderDTO> borders = countryBorderService.getAllBorders();
        return ResponseEntity.ok(borders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryBorderDTO> getBorderById(@PathVariable UUID id) {
        CountryBorderDTO border = countryBorderService.getBorderById(id);
        return ResponseEntity.ok(border);
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<CountryBorderDTO>> getBordersByCountry(@PathVariable UUID countryId) {
        List<CountryBorderDTO> borders = countryBorderService.getBordersByCountry(countryId);
        return ResponseEntity.ok(borders);
    }

    @PostMapping
    public ResponseEntity<CountryBorderDTO> createBorder(@RequestBody CountryBorderDTO borderDTO) {
        CountryBorderDTO createdBorder = countryBorderService.createBorder(borderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBorder);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryBorderDTO> updateBorder(
            @PathVariable UUID id,
            @RequestBody CountryBorderDTO borderDTO) {
        CountryBorderDTO updatedBorder = countryBorderService.updateBorder(id, borderDTO);
        return ResponseEntity.ok(updatedBorder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorder(@PathVariable UUID id) {
        countryBorderService.deleteBorder(id);
        return ResponseEntity.noContent().build();
    }
}