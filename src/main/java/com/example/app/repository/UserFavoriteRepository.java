package com.example.app.repository;

import com.example.app.model.UserFavorite;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface UserFavoriteRepository extends JpaRepository<UserFavorite, UUID> {
    List<UserFavorite> findByUserId(UUID userId);
    List<UserFavorite> findByUserIdAndEntityType(UUID userId, String entityType);
    Optional<UserFavorite> findByUserIdAndEntityIdAndEntityType(UUID userId, UUID entityId, String entityType);
    
    @Query("SELECT uf FROM UserFavorite uf WHERE uf.user.id = :userId AND uf.entityType = :entityType")
    List<UserFavorite> findFavoritesByUserAndType(@Param("userId") UUID userId, @Param("entityType") String entityType);
    
    boolean existsByUserIdAndEntityIdAndEntityType(UUID userId, UUID entityId, String entityType);
}