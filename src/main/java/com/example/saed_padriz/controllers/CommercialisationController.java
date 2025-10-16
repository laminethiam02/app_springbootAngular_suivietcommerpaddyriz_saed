package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.CommercialisationDTO;
import com.example.saed_padriz.services.CommercialisationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/commercialisations")
@CrossOrigin(origins = "http://localhost:4200")
public class CommercialisationController {

    @Autowired
    private CommercialisationService commercialisationService;

    @GetMapping
    public ResponseEntity<List<CommercialisationDTO>> getAllCommercialisations() {
        List<CommercialisationDTO> commercialisations = commercialisationService.getAllCommercialisations();
        return ResponseEntity.ok(commercialisations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommercialisationDTO> getCommercialisationById(@PathVariable Long id) {
        CommercialisationDTO commercialisation = commercialisationService.getCommercialisationById(id);
        return ResponseEntity.ok(commercialisation);
    }

    @GetMapping("/acheteur/{acheteurId}")
    public ResponseEntity<List<CommercialisationDTO>> getCommercialisationsByAcheteur(@PathVariable Long acheteurId) {
        List<CommercialisationDTO> commercialisations = commercialisationService.getCommercialisationsByAcheteur(acheteurId);
        return ResponseEntity.ok(commercialisations);
    }

    @PostMapping
    public ResponseEntity<CommercialisationDTO> createCommercialisation(@Valid @RequestBody CommercialisationDTO commercialisationDTO) {
        CommercialisationDTO createdCommercialisation = commercialisationService.createCommercialisation(commercialisationDTO);
        return new ResponseEntity<>(createdCommercialisation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommercialisationDTO> updateCommercialisation(@PathVariable Long id, @Valid @RequestBody CommercialisationDTO commercialisationDTO) {
        CommercialisationDTO updatedCommercialisation = commercialisationService.updateCommercialisation(id, commercialisationDTO);
        return ResponseEntity.ok(updatedCommercialisation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommercialisation(@PathVariable Long id) {
        commercialisationService.deleteCommercialisation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<CommercialisationDTO>> searchCommercialisations(@RequestParam String keyword) {
        List<CommercialisationDTO> commercialisations = commercialisationService.searchCommercialisations(keyword);
        return ResponseEntity.ok(commercialisations);
    }

    @GetMapping("/total-ventes")
    public ResponseEntity<Double> getTotalVentesByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        Double totalVentes = commercialisationService.getTotalVentesByPeriod(start, end);
        return ResponseEntity.ok(totalVentes);
    }
}
