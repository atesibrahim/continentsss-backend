package com.example.app.service;

import com.example.app.model.CountryBorder;
import com.example.app.repository.CountryBorderRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class CountryBorderService {
    
    @Autowired
    private CountryBorderRepository countryBorderRepository;
    
    @Transactional(readOnly = true)
    public Optional<CountryBorder> findById(UUID id) {
        return countryBorderRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public List<CountryBorder> findByCountryId(UUID countryId) {
        return countryBorderRepository.findByCountryId(countryId);
    }
    
    @Transactional(readOnly = true)
    public List<CountryBorder> findByBorderCountryId(UUID borderCountryId) {
        return countryBorderRepository.findByBorderCountryId(borderCountryId);
    }
    
    @Transactional(readOnly = true)
    public Optional<CountryBorder> findByCountryIdAndBorderCountryId(UUID countryId, UUID borderCountryId) {
        return countryBorderRepository.findByCountryIdAndBorderCountryId(countryId, borderCountryId);
    }
    
    @Transactional(readOnly = true)
    public Page<CountryBorder> findAll(Pageable pageable) {
        return countryBorderRepository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<CountryBorder> findByLengthGreaterThan(Double length) {
        return countryBorderRepository.findByLengthGreaterThan(length);
    }
    
    @Transactional
    public CountryBorder save(CountryBorder countryBorder) {
        return countryBorderRepository.save(countryBorder);
    }
    
    @Transactional
    public CountryBorder update(UUID id, CountryBorder borderDetails) {
        Optional<CountryBorder> existingBorder = countryBorderRepository.findById(id);
        if (existingBorder.isPresent()) {
            CountryBorder border = existingBorder.get();
            if (borderDetails.getCountryId() != null) {
                border.setCountryId(borderDetails.getCountryId());
            }
            if (borderDetails.getBorderCountryId() != null) {
                border.setBorderCountryId(borderDetails.getBorderCountryId());
            }
            if (borderDetails.getLength() != null) {
                border.setLength(borderDetails.getLength());
            }
            if (borderDetails.getBorderType() != null) {
                border.setBorderType(borderDetails.getBorderType());
            }
            return countryBorderRepository.save(border);
        }
        return null;
    }
    
    @Transactional
    public void delete(UUID id) {
        countryBorderRepository.deleteById(id);
    }
    
    @Transactional
    public void deleteByCountryId(UUID countryId) {
        List<CountryBorder> borders = countryBorderRepository.findByCountryId(countryId);
        countryBorderRepository.deleteAll(borders);
    }
    
    @Transactional(readOnly = true)
    public long countByCountryId(UUID countryId) {
        return countryBorderRepository.findByCountryId(countryId).size();
    }
    
    @Transactional(readOnly = true)
    public long countAll() {
        return countryBorderRepository.count();
    }
}