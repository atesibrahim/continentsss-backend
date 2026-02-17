package com.example.app.controller;

import com.example.app.dto.CountryStatisticDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.service.CountryStatisticService;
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

public class CountryStatisticController {

    private final CountryStatisticService countryStatisticService;

    @GetMapping
    public ResponseEntity<Page<CountryStatisticDTO>> getAllCountryStatistics(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {
        log.info("Fetching all country statistics with pagination: page={}, size={}", page, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<CountryStatisticDTO> result = countryStatisticService.getAllCountryStatistics(pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryStatisticDTO> getCountryStatisticById(@PathVariable UUID id) {
        log.info("Fetching country statistic with id: {}", id);
        CountryStatisticDTO result = countryStatisticService.getCountryStatisticById(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<CountryStatisticDTO>> getStatisticsByCountry(@PathVariable UUID countryId) {
        log.info("Fetching statistics for country: {}", countryId);
        List<CountryStatisticDTO> result = countryStatisticService.getStatisticsByCountry(countryId);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<CountryStatisticDTO> createCountryStatistic(
            @RequestBody CountryStatisticDTO countryStatisticDTO) {
        log.info("Creating new country statistic for country: {}", countryStatisticDTO.getCountryId());
        if (countryStatisticDTO.getCountryId() == null || countryStatisticDTO.getStatisticKey() == null) {
            throw new BadRequestException("Country ID and statistic key are required");
        }
        CountryStatisticDTO result = countryStatisticService.createCountryStatistic(countryStatisticDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryStatisticDTO> updateCountryStatistic(
            @PathVariable UUID id,
            @RequestBody CountryStatisticDTO countryStatisticDTO) {
        log.info("Updating country statistic with id: {}", id);
        if (countryStatisticDTO.getStatisticKey() == null) {
            throw new BadRequestException("Statistic key is required");
        }
        CountryStatisticDTO result = countryStatisticService.updateCountryStatistic(id, countryStatisticDTO);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountryStatistic(@PathVariable UUID id) {
        log.info("Deleting country statistic with id: {}", id);
        countryStatisticService.deleteCountryStatistic(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/key/{statisticKey}")
    public ResponseEntity<List<CountryStatisticDTO>> getStatisticsByKey(
            @PathVariable String statisticKey) {
        log.info("Fetching statistics with key: {}", statisticKey);
        List<CountryStatisticDTO> result = countryStatisticService.getStatisticsByKey(statisticKey);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/country/{countryId}/key/{statisticKey}")
    public ResponseEntity<CountryStatisticDTO> getStatisticByCountryAndKey(
            @PathVariable UUID countryId,
            @PathVariable String statisticKey) {
        log.info("Fetching statistic for country: {} with key: {}", countryId, statisticKey);
        CountryStatisticDTO result = countryStatisticService.getStatisticByCountryAndKey(countryId, statisticKey);
        return ResponseEntity.ok(result);
    }
}