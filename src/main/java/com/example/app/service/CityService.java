package com.example.app.service;

import com.example.app.dto.CityDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ConflictException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.City;
import com.example.app.model.Country;
import com.example.app.repository.CityRepository;
import com.example.app.repository.CountryRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CityService {

    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;
    private final AuditLogService auditLogService;

    public CityDTO createCity(UUID countryId, CityDTO dto) {
        log.info("Creating city for country: {}", countryId);
        
        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new BadRequestException("City name is required");
        }

        Country country = countryRepository.findById(countryId)
            .orElseThrow(() -> new ResourceNotFoundException("Country not found with id: " + countryId));

        boolean exists = cityRepository.existsByNameAndCountryId(dto.getName(), countryId);
        if (exists) {
            throw new ConflictException("City already exists in this country");
        }

        City city = City.builder()
            .name(dto.getName())
            .country(country)
            .latitude(dto.getLatitude())
            .longitude(