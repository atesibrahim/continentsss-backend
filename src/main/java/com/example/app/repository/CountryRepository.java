package com.example.app.repository;

import com.example.app.model.Country;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface CountryRepository extends JpaRepository<Country, UUID> {
    Optional<Country> findByCode(String code);
    Optional<Country> findByName(String name);
    List<Country> findByContinentId(UUID continentId);
    List<Country> findByIsActiveTrue();
    Page<Country> findByIsActiveTrue(Pageable pageable);
    
    @Query("SELECT c FROM Country c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(c.officialName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Country> searchByName(@Param("name") String name);
    
    @Query("SELECT c FROM Country c WHERE c.continent.id = :continentId AND c.isActive = true")
    List<Country> findActiveCountriesByContinent(@Param("continentId") UUID continentId);
    
    @Query("SELECT c FROM Country c WHERE c.population > :minPopulation ORDER BY c.population DESC")
    List<Country> findByMinPopulation(@Param("minPopulation") Long minPopulation);
}