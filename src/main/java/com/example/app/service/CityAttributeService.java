package com.example.app.service;

import com.example.app.dto.CityAttributeDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.City;
import com.example.app.model.CityAttribute;
import com.example.app.repository.CityAttributeRepository;
import com.example.app.repository.CityRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CityAttributeService {

    private final CityAttributeRepository cityAttributeRepository;
    private final CityRepository cityRepository;
    private final AuditLogService auditLogService;

    public CityAttributeDTO createAttribute(UUID cityId, CityAttributeDTO dto) {
        log.info("Creating city attribute for city: {}", cityId);

        if (dto.getAttributeKey() == null || dto.getAttributeKey().isBlank()) {
            throw new BadRequestException("Attribute key cannot be empty");
        }

        if (dto.getAttributeValue() == null || dto.getAttributeValue().isBlank()) {
            throw new BadRequestException("Attribute value cannot be empty");
        }

        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + cityId));

        CityAttribute attribute = CityAttribute.builder()
                .city(city)
                .attributeKey(dto.getAttributeKey().trim())
                .attributeValue(dto.getAttributeValue().trim())
                .build();

        CityAttribute savedAttribute = cityAttributeRepository.save(attribute);
        auditLogService.logAction(null, "CREATE", "CityAttribute", savedAttribute.getId());

        log.info("City attribute created successfully: {}", savedAttribute.getId());
        return mapToDTO(savedAttribute);
    }

    @Transactional(readOnly = true)
    public CityAttributeDTO getAttributeById(UUID attributeId) {
        log.info("Fetching city attribute: {}", attributeId);

        CityAttribute attribute = cityAttributeRepository.findById(attributeId)
                .orElseThrow(() -> new ResourceNotFoundException("City attribute not found with id: " + attributeId));

        return mapToDTO(attribute);
    }

    @Transactional(readOnly = true)
    public List<CityAttributeDTO> getAttributesByCity(UUID cityId) {
        log.info("Fetching attributes for city: {}", cityId);

        if (!cityRepository.existsById(cityId)) {
            throw new ResourceNotFoundException("City not found with id: " + cityId);
        }

        return cityAttributeRepository.findByCityId(cityId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<CityAttributeDTO> getAttributesByCity(UUID cityId, Pageable pageable) {
        log.info("Fetching paginated attributes for city: {}", cityId);

        if (!cityRepository.existsById(cityId)) {
            throw new ResourceNotFoundException("City not found with id: " + cityId);
        }

        return cityAttributeRepository.findByCityId(cityId, pageable)
                .map(this::mapToDTO);
    }

    @Transactional(readOnly = true)
    public List<CityAttributeDTO> getAttributesByKey(String attributeKey) {
        log.info("Fetching attributes by key: {}", attributeKey);

        if (attributeKey == null || attributeKey.isBlank()) {
            throw new BadRequestException("Attribute key cannot be empty");
        }

        return cityAttributeRepository.findByAttributeKey(attributeKey)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public CityAttributeDTO updateAttribute(UUID attributeId, CityAttributeDTO dto) {
        log.info("Updating city attribute: {}", attributeId);

        CityAttribute attribute = cityAttributeRepository.findById(attributeId)
                .orElseThrow(() -> new ResourceNotFoundException("City attribute not found with id: " + attributeId));

        if (dto.getAttributeKey() != null && !dto.getAttributeKey().isBlank()) {
            attribute.setAttributeKey(dto.getAttributeKey().trim());
        }

        if (dto.getAttributeValue() != null && !dto.getAttributeValue().isBlank()) {
            attribute.setAttributeValue(dto.getAttributeValue().trim());
        }

        CityAttribute updatedAttribute = cityAttributeRepository.save(attribute);
        auditLogService.logAction(null, "UPDATE", "CityAttribute", attributeId);

        log.info("City attribute updated successfully: {}", attributeId);
        return mapToDTO(updatedAttribute);
    }

    public void deleteAttribute(UUID attributeId) {
        log.info("Deleting city attribute: {}", attributeId);

        if (!cityAttributeRepository.existsById(attributeId)) {
            throw new ResourceNotFoundException("City attribute not found with id: " + attributeId);
        }

        cityAttributeRepository.deleteById(attributeId);
        auditLogService.logAction(null, "DELETE", "CityAttribute", attributeId);

        log.info("City attribute deleted successfully: {}", attributeId);
    }

    public void deleteAttributesByCity(UUID cityId) {
        log.info("Deleting all attributes for city: {}", cityId);

        if (!cityRepository.existsById(cityId)) {
            throw new ResourceNotFoundException("City not found with id: " + cityId);
        }

        cityAttributeRepository.deleteByCityId(cityId);
        auditLogService.logAction(null, "DELETE_BATCH", "CityAttribute", cityId);

        log.info("All attributes deleted for city: {}", cityId);
    }

    private CityAttributeDTO mapToDTO(CityAttribute attribute) {
        return CityAttributeDTO.builder()
                .id(attribute.getId())
                .cityId(attribute.getCity().getId())
                .attributeKey(attribute.getAttributeKey())
                .attributeValue(attribute.getAttributeValue())
                .build();
    }
}