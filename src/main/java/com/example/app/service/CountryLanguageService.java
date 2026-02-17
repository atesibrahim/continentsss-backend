package com.example.app.service;

import com.example.app.dto.CountryLanguageDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ConflictException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Country;
import com.example.app.model.CountryLanguage;
import com.example.app.repository.CountryLanguageRepository;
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

public class CountryLanguageService {

    private final CountryLanguageRepository countryLanguageRepository;
    private final CountryRepository countryRepository;
    private final AuditLogService auditLogService;

    public CountryLanguageDTO createCountryLanguage(UUID countryId, CountryLanguageDTO dto) {
        log.info("Creating country language for country: {}", countryId);
        
        if (dto.getLanguageCode() == null || dto.getLanguageCode().isBlank()) {
            throw new BadRequestException("Language code is required");
        }
        
        if (dto.getLanguageName() == null || dto.getLanguageName().isBlank()) {
            throw new BadRequestException("Language name is required");
        }

        Country country = countryRepository.findById(countryId)
            .orElseThrow(() -> new ResourceNotFoundException("Country not found with id: " + countryId));

        boolean exists = countryLanguageRepository.existsByCountryIdAndLanguageCode(countryId, dto.getLanguageCode());
        if (exists) {
            throw new ConflictException("Language already exists for this country");
        }

        CountryLanguage countryLanguage = CountryLanguage.builder()
            .country(country)
            .languageCode(dto.getLanguageCode())
            .languageName(dto.getLanguageName())
            .isOfficial(dto.getIsOfficial() != null ? dto.getIsOfficial() : false)
            .build();

        CountryLanguage saved = countryLanguageRepository.save(countryLanguage);
        auditLogService.logAction("CREATE", "CountryLanguage", saved.getId());
        
        log.info("Country language created successfully with id: {}", saved.getId());
        return mapToDTO(saved);
    }

    public CountryLanguageDTO getCountryLanguageById(UUID id) {
        log.info("Fetching country language with id: {}", id);
        
        CountryLanguage countryLanguage = countryLanguageRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country language not found with id: " + id));
        
        return mapToDTO(countryLanguage);
    }

    public Page<CountryLanguageDTO> getLanguagesByCountry(UUID countryId, Pageable pageable) {
        log.info("Fetching languages for country: {}", countryId);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryLanguageRepository.findByCountryId(countryId, pageable)
            .map(this::mapToDTO);
    }

    public List<CountryLanguageDTO> getOfficialLanguagesByCountry(UUID countryId) {
        log.info("Fetching official languages for country: {}", countryId);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryLanguageRepository.findByCountryIdAndIsOfficialTrue(countryId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }

    public CountryLanguageDTO updateCountryLanguage(UUID id, CountryLanguageDTO dto) {
        log.info("Updating country language with id: {}", id);
        
        CountryLanguage countryLanguage = countryLanguageRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country language not found with id: " + id));

        if (dto.getLanguageName() != null && !dto.getLanguageName().isBlank()) {
            countryLanguage.setLanguageName(dto.getLanguageName());
        }

        if (dto.getIsOfficial() != null) {
            countryLanguage.setIsOfficial(dto.getIsOfficial());
        }

        CountryLanguage updated = countryLanguageRepository.save(countryLanguage);
        auditLogService.logAction("UPDATE", "CountryLanguage", updated.getId());
        
        log.info("Country language updated successfully with id: {}", updated.getId());
        return mapToDTO(updated);
    }

    public void deleteCountryLanguage(UUID id) {
        log.info("Deleting country language with id: {}", id);
        
        CountryLanguage countryLanguage = countryLanguageRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Country language not found with id: " + id));

        countryLanguageRepository.delete(countryLanguage);
        auditLogService.logAction("DELETE", "CountryLanguage", id);
        
        log.info("Country language deleted successfully with id: {}", id);
    }

    public long getLanguageCountByCountry(UUID countryId) {
        log.info("Counting languages for country: {}", countryId);
        
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country not found with id: " + countryId);
        }

        return countryLanguageRepository.countByCountryId(countryId);
    }

    private CountryLanguageDTO mapToDTO(CountryLanguage countryLanguage) {
        return CountryLanguageDTO.builder()
            .id(countryLanguage.getId())
            .countryId(countryLanguage.getCountry().getId())
            .languageCode(countryLanguage.getLanguageCode())
            .languageName(countryLanguage.getLanguageName())
            .isOfficial(countryLanguage.getIsOfficial())
            .build();
    }
}