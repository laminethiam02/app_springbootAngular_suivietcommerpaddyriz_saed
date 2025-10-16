package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.PaddyDTO;
import com.example.saed_padriz.services.PaddyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paddies")
@CrossOrigin(origins = "http://localhost:4200")
public class PaddyController {

    @Autowired
    private PaddyService paddyService;

    @GetMapping
    public ResponseEntity<List<PaddyDTO>> getAllPaddies() {
        List<PaddyDTO> paddies = paddyService.getAllPaddies();
        return ResponseEntity.ok(paddies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaddyDTO> getPaddyById(@PathVariable Long id) {
        PaddyDTO paddy = paddyService.getPaddyById(id);
        return ResponseEntity.ok(paddy);
    }

    @GetMapping("/producteur/{producteurId}")
    public ResponseEntity<List<PaddyDTO>> getPaddiesByProducteur(@PathVariable Long producteurId) {
        List<PaddyDTO> paddies = paddyService.getPaddiesByProducteur(producteurId);
        return ResponseEntity.ok(paddies);
    }

    @PostMapping
    public ResponseEntity<PaddyDTO> createPaddy(@Valid @RequestBody PaddyDTO paddyDTO) {
        PaddyDTO createdPaddy = paddyService.createPaddy(paddyDTO);
        return new ResponseEntity<>(createdPaddy, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaddyDTO> updatePaddy(@PathVariable Long id, @Valid @RequestBody PaddyDTO paddyDTO) {
        PaddyDTO updatedPaddy = paddyService.updatePaddy(id, paddyDTO);
        return ResponseEntity.ok(updatedPaddy);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaddy(@PathVariable Long id) {
        paddyService.deletePaddy(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<PaddyDTO>> searchPaddies(@RequestParam String keyword) {
        List<PaddyDTO> paddies = paddyService.searchPaddies(keyword);
        return ResponseEntity.ok(paddies);
    }

    @GetMapping("/zone/{zoneId}/total-quantite")
    public ResponseEntity<Double> getTotalQuantiteByZone(@PathVariable Long zoneId) {
        Double totalQuantite = paddyService.getTotalQuantiteByZone(zoneId);
        return ResponseEntity.ok(totalQuantite);
    }
}
