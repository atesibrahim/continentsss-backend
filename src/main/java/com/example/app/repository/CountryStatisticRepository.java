package com.example.app.repository;

import com.example.app.model.CountryStatistic;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CountryStatisticRepository extends JpaRepository<CountryStatistic, UUID> {
    List<CountryStatistic> findByCountryId(UUID countryId);
    Optional<CountryStatistic> findByCountryIdAndStatisticYear(UUID countryId, Integer year);
    
    @Query("SELECT cs FROM CountryStatistic cs WHERE cs.country.id = :countryId ORDER BY cs.statisticYear DESC")
    List<CountryStatistic> findStatisticsByCountryOrderedByYear(@Param("countryId") UUID countryId);
    
    @Query("SELECT cs FROM CountryStatistic cs WHERE cs.gdpUsd > :minGdp ORDER BY cs.gdpUsd DESC")
    List<CountryStatistic> findByMinGdp(@Param("minGdp") Long minGdp);
}