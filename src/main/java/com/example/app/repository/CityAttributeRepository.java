package com.example.app.repository;

import com.example.app.model.CityAttribute;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CityAttributeRepository extends JpaRepository<CityAttribute, UUID> {
    List<CityAttribute> findByCityId(UUID cityId);
    Optional<CityAttribute> findByCityIdAndAttributeKey(UUID cityId, String attributeKey);
    void deleteByCityId(UUID cityId);
}