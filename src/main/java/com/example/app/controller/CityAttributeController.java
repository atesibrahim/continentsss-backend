package com.example.app.controller;

import com.example.app.dto.CityAttributeDTO;
import com.example.app.service.CityAttributeService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class CityAttributeController {
    private final CityAttributeService cityAttributeService;

    @GetMapping
    public ResponseEntity<List<CityAttributeDTO>> getAllAttributes() {
        List<CityAttributeDTO> attributes = cityAttributeService.getAllAttributes();
        return ResponseEntity.ok(attributes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CityAttributeDTO> getAttributeById(@PathVariable UUID id) {
        CityAttributeDTO attribute = cityAttributeService.getAttributeById(id);
        return ResponseEntity.ok(attribute);
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<CityAttributeDTO>> getAttributesByCity(@PathVariable UUID cityId) {
        List<CityAttributeDTO> attributes = cityAttributeService.getAttributesByCity(cityId);
        return ResponseEntity.ok(attributes);
    }

    @PostMapping
    public ResponseEntity<CityAttributeDTO> createAttribute(@RequestBody CityAttributeDTO attributeDTO) {
        CityAttributeDTO createdAttribute = cityAttributeService.createAttribute(attributeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAttribute);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CityAttributeDTO> updateAttribute(
            @PathVariable UUID id,
            @RequestBody CityAttributeDTO attributeDTO) {
        CityAttributeDTO updatedAttribute = cityAttributeService.updateAttribute(id, attributeDTO);
        return ResponseEntity.ok(updatedAttribute);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttribute(@PathVariable UUID id) {
        cityAttributeService.deleteAttribute(id);
        return ResponseEntity.noContent().build();
    }
}