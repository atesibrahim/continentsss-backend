package com.example.app.repository;

import com.example.app.model.CountryLanguage;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CountryLanguageRepository extends JpaRepository<CountryLanguage, UUID> {
    List<CountryLanguage> findByCountryId(UUID countryId);
    List<CountryLanguage> findByCountryIdAndIsOfficialTrue(UUID countryId);
    Optional<CountryLanguage> findByCountryIdAndLanguageCode(UUID countryId, String languageCode);
    
    @Query("SELECT cl FROM CountryLanguage cl WHERE cl.country.id = :countryId ORDER BY cl.percentage DESC")
    List<CountryLanguage> findLanguagesByCountryOrderedByPercentage(@Param("countryId") UUID countryId);
}