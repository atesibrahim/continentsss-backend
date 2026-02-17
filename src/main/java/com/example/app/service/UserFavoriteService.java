package com.example.app.service;

import com.example.app.model.UserFavorite;
import com.example.app.repository.UserFavoriteRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class UserFavoriteService {
    
    @Autowired
    private UserFavoriteRepository userFavoriteRepository;
    
    @Transactional(readOnly = true)
    public Optional<UserFavorite> findById(UUID id) {
        return userFavoriteRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public List<UserFavorite> findByUserId(UUID userId) {
        return userFavoriteRepository.findByUserId(userId);
    }
    
    @Transactional(readOnly = true)
    public List<UserFavorite> findByUserIdAndFavoriteType(UUID userId, String favoriteType) {
        return userFavoriteRepository.findByUserIdAndFavoriteType(userId, favoriteType);
    }
    
    @Transactional(readOnly = true)
    public Optional<UserFavorite> findByUserIdAndFavoriteId(UUID userId, UUID favoriteId) {
        return userFavoriteRepository.findByUserIdAndFavoriteId(userId, favoriteId);
    }
    
    @Transactional(readOnly = true)
    public Page<UserFavorite> findAll(Pageable pageable) {
        return userFavoriteRepository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public boolean isFavorite(UUID userId, UUID favoriteId) {
        return userFavoriteRepository.findByUserIdAndFavoriteId(userId, favoriteId).isPresent();
    }
    
    @Transactional
    public UserFavorite addFavorite(UUID userId, UUID favoriteId, String favoriteType) {
        if (isFavorite(userId, favoriteId)) {
            return userFavoriteRepository.findByUserIdAndFavoriteId(userId, favoriteId).get();
        }
        
        UserFavorite favorite = new UserFavorite();
        favorite.setId(UUID.randomUUID());
        favorite.setUserId(userId);
        favorite.setFavoriteId(favoriteId);
        favorite.setFavoriteType(favoriteType);
        favorite.setCreatedAt(LocalDateTime.now());
        return userFavoriteRepository.save(favorite);
    }
    
    @Transactional
    public void removeFavorite(UUID userId, UUID favoriteId) {
        Optional<UserFavorite> favorite = userFavoriteRepository.findByUserIdAndFavoriteId(userId, favoriteId);
        if (favorite.isPresent()) {
            userFavoriteRepository.deleteById(favorite.get().getId());
        }
    }
    
    @Transactional
    public void removeFavoriteById(UUID id) {
        userFavoriteRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public long countByUserId(UUID userId) {
        return userFavoriteRepository.findByUserId(userId).size();
    }
    
    @Transactional(readOnly = true)
    public long countAll() {
        return userFavoriteRepository.count();
    }
}