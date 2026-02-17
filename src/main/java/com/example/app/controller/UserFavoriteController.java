package com.example.app.controller;

import com.example.app.dto.UserFavoriteDTO;
import com.example.app.service.UserFavoriteService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class UserFavoriteController {
    private final UserFavoriteService userFavoriteService;

    @GetMapping
    public ResponseEntity<List<UserFavoriteDTO>> getAllFavorites() {
        List<UserFavoriteDTO> favorites = userFavoriteService.getAllFavorites();
        return ResponseEntity.ok(favorites);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserFavoriteDTO> getFavoriteById(@PathVariable UUID id) {
        UserFavoriteDTO favorite = userFavoriteService.getFavoriteById(id);
        return ResponseEntity.ok(favorite);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserFavoriteDTO>> getFavoritesByUser(@PathVariable UUID userId) {
        List<UserFavoriteDTO> favorites = userFavoriteService.getFavoritesByUser(userId);
        return ResponseEntity.ok(favorites);
    }

    @PostMapping
    public ResponseEntity<UserFavoriteDTO> addFavorite(@RequestBody UserFavoriteDTO favoriteDTO) {
        UserFavoriteDTO createdFavorite = userFavoriteService.addFavorite(favoriteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFavorite);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeFavorite(@PathVariable UUID id) {
        userFavoriteService.removeFavorite(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/{userId}/entity/{entityId}")
    public ResponseEntity<Void> removeFavoriteByUserAndEntity(
            @PathVariable UUID userId,
            @PathVariable UUID entityId) {
        userFavoriteService.removeFavoriteByUserAndEntity(userId, entityId);
        return ResponseEntity.noContent().build();
    }
}