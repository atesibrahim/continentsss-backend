package com.example.app.controller;

import com.example.app.dto.CountryLanguageDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.service.CountryLanguageService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public class CountryLanguageController {

    private final CountryLanguageService countryLanguageService;

    @GetMapping
    public ResponseEntity<Page<CountryLanguageDTO>> getAllCountryLanguages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {
        log.info("Fetching all country languages with pagination: page={}, size={}", page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<CountryLanguageDTO> result = countryLanguageService.getAllCountryLanguages(pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryLanguageDTO> getCountryLanguageById(@PathVariable UUID id) {
        log.info("Fetching country language with id: {}", id);
        CountryLanguageDTO result = countryLanguageService.getCountryLanguageById(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<CountryLanguageDTO>> getLanguagesByCountry(@PathVariable UUID countryId) {
        log.info("Fetching languages for country: {}", countryId);
        List<CountryLanguageDTO> result = countryLanguageService.getLanguagesByCountry(countryId);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<CountryLanguageDTO> createCountryLanguage(
            @RequestBody CountryLanguageDTO countryLanguageDTO) {
        log.info("Creating new country language for country: {}", countryLanguageDTO.getCountryId());
        if (countryLanguageDTO.getCountryId() == null || countryLanguageDTO.getLanguageCode() == null) {
            throw new BadRequestException("Country ID and language code are required");
        }
        CountryLanguageDTO result = countryLanguageService.createCountryLanguage(countryLanguageDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryLanguageDTO> updateCountryLanguage(
            @PathVariable UUID id,
            @RequestBody CountryLanguageDTO countryLanguageDTO) {
        log.info("Updating country language with id: {}", id);
        if (countryLanguageDTO.getLanguageCode() == null) {
            throw new BadRequestException("Language code is required");
        }
        CountryLanguageDTO result = countryLanguageService.updateCountryLanguage(id, countryLanguageDTO);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountryLanguage(@PathVariable UUID id) {
        log.info("Deleting country language with id: {}", id);
        countryLanguageService.deleteCountryLanguage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/code/{languageCode}")
    public ResponseEntity<List<CountryLanguageDTO>> getCountriesByLanguageCode(
            @PathVariable String languageCode) {
        log.info("Fetching countries with language code: {}", languageCode);
        List<CountryLanguageDTO> result = countryLanguageService.getCountriesByLanguageCode(languageCode);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/official/{countryId}")
    public ResponseEntity<List<CountryLanguageDTO>> getOfficialLanguagesByCountry(
            @PathVariable UUID countryId) {
        log.info("Fetching official languages for country: {}", countryId);
        List<CountryLanguageDTO> result = countryLanguageService.getOfficialLanguagesByCountry(countryId);
        return ResponseEntity.ok(result);
    }
}