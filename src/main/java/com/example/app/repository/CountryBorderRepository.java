package com.example.app.repository;

import com.example.app.model.CountryBorder;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CountryBorderRepository extends JpaRepository<CountryBorder, UUID> {
    List<CountryBorder> findByCountryId(UUID countryId);
    List<CountryBorder> findByBorderCountryId(UUID borderCountryId);
    Optional<CountryBorder> findByCountryIdAndBorderCountryId(UUID countryId, UUID borderCountryId);
    
    @Query("SELECT cb FROM CountryBorder cb WHERE cb.country.id = :countryId OR cb.borderCountry.id = :countryId")
    List<CountryBorder> findBordersByCountryId(@Param("countryId") UUID countryId);
}