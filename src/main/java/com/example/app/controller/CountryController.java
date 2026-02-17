package com.example.app.controller;

import com.example.app.dto.CountryDTO;
import com.example.app.service.CountryService;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

public class CountryController {

    @Autowired
    private CountryService countryService;

    @GetMapping
    public ResponseEntity<List<CountryDTO>> getAllCountries() {
        List<CountryDTO> countries = countryService.getAllCountries();
        return ResponseEntity.ok(countries);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryDTO> getCountryById(@PathVariable UUID id) {
        CountryDTO country = countryService.getCountryById(id);
        return ResponseEntity.ok(country);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<CountryDTO> getCountryByCode(@PathVariable String code) {
        CountryDTO country = countryService.getCountryByCode(code);
        return ResponseEntity.ok(country);
    }

    @GetMapping("/continent/{continentId}")
    public ResponseEntity<List<CountryDTO>> getCountriesByContinent(@PathVariable UUID continentId) {
        List<CountryDTO> countries = countryService.getCountriesByContinent(continentId);
        return ResponseEntity.ok(countries);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<CountryDTO>> searchCountries(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CountryDTO> countries = countryService.searchCountries(name, pageable);
        return ResponseEntity.ok(countries);
    }

    @PostMapping
    public ResponseEntity<CountryDTO> createCountry(@RequestBody CountryDTO countryDTO) {
        CountryDTO created = countryService.createCountry(countryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity