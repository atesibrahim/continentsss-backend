package com.example.app.service;

import com.example.app.dto.ContinentDTO;
import com.example.app.exception.DuplicateResourceException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.Continent;
import com.example.app.repository.ContinentRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class ContinentService {
    private final ContinentRepository continentRepository;
    
    public ContinentDTO.Response createContinent(ContinentDTO.CreateRequest request) {
        log.info("Creating continent with code: {}", request.getCode());
        
        if (continentRepository.findByCode(request.getCode()).isPresent()) {
            log.warn("Continent with code {} already exists", request.getCode());
            throw new DuplicateResourceException("Continent with code " + request.getCode() + " already exists");
        }
        
        Continent continent = Continent.builder()
            .code(request.getCode())
            .name(request.getName())
            .description(request.getDescription())
            .areaKm2(request.getAreaKm2())
            .population(request.getPopulation())
            .build();
        
        continent = continentRepository.save(continent);
        log.info("Continent created successfully with id: {}", continent.getId());
        return mapToResponse(continent);
    }
    
    @Transactional(readOnly = true)
    public ContinentDTO.Response getContinentById(UUID id) {
        log.info("Fetching continent with id: {}", id);
        Continent continent = continentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Continent not found with id: " + id));
        return mapToResponse(continent);
    }
    
    @Transactional(readOnly = true)
    public ContinentDTO.Response getContinentByCode(String code) {
        log.info("Fetching continent with code: {}", code);
        Continent continent = continentRepository.findByCode(code)
            .orElseThrow(() -> new ResourceNotFoundException("Continent not found with code: " + code));
        return mapToResponse(continent);
    }
    
    @Transactional(readOnly = true)
    public List<ContinentDTO.Response> getAllContinents() {
        log.info("Fetching all continents");
        return continentRepository.findAll().stream()
            .map(this::mapToResponse)
            .toList();
    }
    
    @Transactional(readOnly = true)
    public List<ContinentDTO.Response> searchContinents(String name) {
        log.info("Searching continents by name: {}", name);
        return continentRepository.searchByName(name).stream()
            .map(this::mapToResponse)
            .toList();
    }
    
    public ContinentDTO.Response updateContinent(UUID id, ContinentDTO.UpdateRequest request) {
        log.info("Updating continent with id: {}", id);
        Continent continent = continentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Continent not found with id: " + id));
        
        if (request.getName() != null) {
            continent.setName(request.getName());
        }
        if (request.getDescription() != null) {
            continent.setDescription(request.getDescription());
        }
        if (request.getAreaKm2() != null) {
            continent.setAreaKm2(request.getAreaKm2());
        }
        if (request.getPopulation() != null) {
            continent.setPopulation(request.getPopulation());
        }
        
        continent = continentRepository.save(continent);
        log.info("Continent updated successfully with id: {}", id);
        return mapToResponse(continent);
    }
    
    public void deleteContinent(UUID id) {
        log.info("Deleting continent with id: {}", id);
        if (!continentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Continent not foun