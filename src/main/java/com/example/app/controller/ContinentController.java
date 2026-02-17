package com.example.app.controller;

import com.example.app.dto.ContinentDTO;
import com.example.app.service.ContinentService;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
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

public class ContinentController {

    @Autowired
    private ContinentService continentService;

    @GetMapping
    public ResponseEntity<List<ContinentDTO>> getAllContinents() {
        List<ContinentDTO> continents = continentService.getAllContinents();
        return ResponseEntity.ok(continents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContinentDTO> getContinentById(@PathVariable UUID id) {
        ContinentDTO continent = continentService.getContinentById(id);
        return ResponseEntity.ok(continent);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ContinentDTO> getContinentByCode(@PathVariable String code) {
        ContinentDTO continent = continentService.getContinentByCode(code);
        return ResponseEntity.ok(continent);
    }

    @PostMapping
    public ResponseEntity<ContinentDTO> createContinent(@RequestBody ContinentDTO continentDTO) {
        ContinentDTO created = continentService.createContinent(continentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContinentDTO> updateContinent(
            @PathVariable UUID id, @RequestBody ContinentDTO continentDTO) {
        ContinentDTO updated = continentService.updateContinent(id, continentDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContinent(@PathVariable UUID id) {
        continentService.deleteContinent(id);
        return ResponseEntity.noContent().build();
    }
}