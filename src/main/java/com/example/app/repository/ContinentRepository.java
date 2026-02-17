package com.example.app.repository;

import com.example.app.model.Continent;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface ContinentRepository extends JpaRepository<Continent, UUID> {
    Optional<Continent> findByCode(String code);
    Optional<Continent> findByName(String name);
    
    @Query("SELECT c FROM Continent c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Continent> searchByName(@Param("name") String name);
}