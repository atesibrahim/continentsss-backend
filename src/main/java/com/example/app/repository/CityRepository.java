package com.example.app.repository;

import com.example.app.model.City;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CityRepository extends JpaRepository<City, UUID> {
    List<City> findByCountryId(UUID countryId);
    List<City> findByCountryIdAndIsCapitalTrue(UUID countryId);
    Optional<City> findByNameAndCountryId(String name, UUID countryId);
    Page<City> findByCountryId(UUID countryId, Pageable pageable);
    
    @Query("SELECT c FROM City c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<City> searchByName(@Param("name") String name);
    
    @Query("SELECT c FROM City c WHERE c.country.id = :countryId AND c.isCapital = true")
    Optional<City> findCapitalByCountryId(@Param("countryId") UUID countryId);
    
    @Query("SELECT c FROM City c WHERE c.population > :minPopulation ORDER BY c.population DESC")
    List<City> findByMinPopulation(@Param("minPopulation") Long minPopulation);
}