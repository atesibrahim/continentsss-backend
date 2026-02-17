package com.example.app.service;

import com.example.app.model.Country;
import com.example.app.model.CountryStatistic;
import com.example.app.repository.CountryBorderRepository;
import com.example.app.repository.CountryLanguageRepository;
import com.example.app.repository.CountryRepository;
import com.example.app.repository.CountryStatisticRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CountryService {
    
    @Autowired
    private CountryRepository countryRepository;
    
    @Autowired
    private CountryStatisticRepository countryStatisticRepository;
    
    @Autowired
    private CountryBorderRepository countryBorderRepository;
    
    @Autowired
    private CountryLanguageRepository countryLanguageRepository;
    
    @Transactional(readOnly = true)
    public Optional<Country> findById(UUID id) {
        return countryRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Country> findByCode(String code) {
        return countryRepository.findByCode(code);
    }
    
    @Transactional(readOnly = true)
    public Optional<Country> findByName(String name) {
        return countryRepository.findByName(name);
    }
    
    @Transactional(readOnly = true)
    public List<Country> findByContinentId(UUID continentId) {
        return countryRepository.findByContinentId(continentId);
    }
    
    @Transactional(readOnly = true)
    public Page<Country> findAll(Pageable pageable) {
        return countryRepository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<Country> findByNameContaining(String name) {
        return countryRepository.findByNameContainingIgnoreCase(name);
    }
    
    @Transactional
    public Country save(Country country) {
        return countryRepository.save(country);
    }
    
    @Transactional
    public Country update(UUID id, Country countryDetails) {
        Optional<Country> existingCountry = countryRepository.findById(id);
        if (existingCountry.isPresent()) {
            Country country = existingCountry.get();
            if (countryDetails.getName() != null) {
                country.setName(countryDetails.getName());
            }
            if (countryDetails.getCode() != null) {
                country.setCode(countryDetails.getCode());
            }
            if (countryDetails.getCapital() != null) {
                country.setCapital(countryDetails.getCapital());
            }
            if (countryDetails.getArea() != null) {
                country.setArea(countryDetails.getArea());
            }
            if (countryDetails.getPopulation() != null) {
                country.setPopulation(countryDetails.getPopulation());
            }
            if (countryDetails.getContinentId() != null) {
                country.setContinentId(countryDetails.getContinentId());
            }
            return countryRepository.save(country);
        }
        return null;
    }
    
    @Transactional
    public void delete(UUID id) {
        countryRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public List<CountryStatistic> getCountryStatistics(UUID countryId) {
        return countryStatisticRepository.findByCountryId(countryId);
    }
    
    @Transactional(readOnly = true)
    public Optional<CountryStatistic> getLatestStatistic(UUID countryId) {
        return countryStatisticRepository.findLatestByCountryId(countryId);
    }
    
    @Transactional(readOnly = true)
    public long countAll() {
        return countryRepository.count();
    }
}