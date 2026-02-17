package com.example.app.service;

import com.example.app.dto.CountryStatisticDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ConflictException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Country;
import com.example.app.model.CountryStatistic;
import com.example.app.repository.CountryRepository;
import com.example.app.repository.CountryStatisticRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CountryStatisticService {

    private final CountryStatisticRepository countryStatisticRepository;
    private final CountryRepository countryRepository;
    private final AuditLogService auditLogService;

    public CountryStatisticDTO createCountryStatistic(UUID countryId, CountryStatisticDTO dto) {
        log.info("Creating country statistic for country: {}", countryId);
        
        if (dto.getStatisticKey() == null || dto.getStatisticKey().isBlank()) {
            throw new BadRequestException("Statistic key is required");
        }
        
        if (dto.getStatisticValue() == null || dto.getStatisticValue().isBlank()) {
            throw new BadRequestException("Statistic value is required");
        }

        Country country = countryRepository.findById(countryId)
            .orElseThrow(() -> new ResourceNotFoundException("Country not found with id: " + countryId));

        boolean exists = countryStatisticRepository.existsByCountryIdAndStatisticKey(countryId, dto.getStatisticKey());
        if (exists) {
            throw new ConflictException("Statistic key already exists for this country");
        }

        CountryStatistic countryStatistic = CountryStatistic.builder()
            .country(country)
            .statisticKey(dto.getStatisticKey())
            .statisticValue(dto.getStatisticValue())
            .unit(dto.getUnit())
            .build();

        CountryStatistic saved = countryStatisticRepository.save(countryStatistic);
        auditLogService.logAction("CREATE", "CountryStatistic", saved.getId());
        
        log.info("Country statistic created successfully with id: {}", saved.getId());
        return mapToDTO(saved);
    }

    public CountryStatisticDTO getCountryStatisticById(UUID id) {
        log.info("Fetching country statistic with id: {}", id);
        
        CountryStatistic countryStatistic = countryStatisticRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country statistic not found with id: " + id));
        
        return mapToDTO(countryStatistic);
    }

    public Page<CountryStatisticDTO> getStatisticsByCountry(UUID countryId, Pageable pageable) {
        log.info("Fetching statistics for country: {}", countryId);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryStatisticRepository.findByCountryId(countryId, pageable)
            .map(this::mapToDTO);
    }

    public CountryStatisticDTO getStatisticByCountryAndKey(UUID countryId, String statisticKey) {
        log.info("Fetching statistic for country: {} with key: {}", countryId, statisticKey);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        CountryStatistic countryStatistic = countryStatisticRepository.findByCountryIdAndStatisticKey(countryId, statisticKey)
            .orElseThrow(() -> new ResourceNotFoundException("Statistic not found with key: " + statisticKey));
        
        return mapToDTO(countryStatistic);
    }

    public CountryStatisticDTO updateCountryStatistic(UUID id, CountryStatisticDTO dto) {
        log.info("Updating country statistic with id: {}", id);
        
        CountryStatistic countryStatistic = countryStatisticRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country statistic not found with id: " + id));

        if (dto.getStatisticValue() != null && !dto.getStatisticValue().isBlank()) {
            countryStatistic.setStatisticValue(dto.getStatisticValue());
        }

        if (dto.getUnit() != null && !dto.getUnit().isBlank()) {
            countryStatistic.setUnit(dto.getUnit());
        }

        CountryStatistic updated = countryStatisticRepository.save(countryStatistic);
        auditLogService.logAction("UPDATE", "CountryStatistic", updated.getId());
        
        log.info("Country statistic updated successfully with id: {}", updated.getId());
        return mapToDTO(updated);
    }

    public void deleteCountryStatistic(UUID id) {
        log.info("Deleting country statistic with id: {}", id);
        
        CountryStatistic countryStatistic = countryStatisticRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country statistic not found with id: " + id));

        countryStatisticRepository.delete(countryStatistic);
        auditLogService.logAction("DELETE", "CountryStatistic", id);
        
        log.info("Country statistic deleted successfully with id: {}", id);
    }

    public List<CountryStatisticDTO> getStatisticsByCountryAndKey(UUID countryId, String statisticKey) {
        log.info("Fetching statistics for country: {} with key pattern: {}", countryId, statisticKey);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryStatisticRepository.findByCountryIdAndStatisticKeyContaining(countryId, statisticKey)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    public long getStatisticCountByCountry(UUID countryId) {
        log.info("Counting statistics for country: {}", countryId);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryStatisticRepository.countByCountryId(countryId);
    }

    private CountryStatisticDTO mapToDTO(CountryStatistic countryStatistic) {
        return CountryStatisticDTO.builder()
            .id(countryStatistic.getId())
            .countryId(countryStatistic.getCountry().getId())
            .statisticKey(countryStatistic.getStatisticKey())
            .statisticValue(countryStatistic.getStatisticValue())
            .unit(countryStatistic.getUnit())
            .build();
    }
}