package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.AcheteurDTO;
import com.example.saed_padriz.services.AcheteurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/acheteurs")
@CrossOrigin(origins = "http://localhost:4200")
public class AcheteurController {

    @Autowired
    private AcheteurService acheteurService;

    @GetMapping
    public ResponseEntity<List<AcheteurDTO>> getAllAcheteurs() {
        List<AcheteurDTO> acheteurs = acheteurService.getAllAcheteurs();
        return ResponseEntity.ok(acheteurs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AcheteurDTO> getAcheteurById(@PathVariable Long id) {
        AcheteurDTO acheteur = acheteurService.getAcheteurById(id);
        return ResponseEntity.ok(acheteur);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<AcheteurDTO>> getAcheteursByType(@PathVariable String type) {
        List<AcheteurDTO> acheteurs = acheteurService.getAcheteursByType(type);
        return ResponseEntity.ok(acheteurs);
    }

    @PostMapping
    public ResponseEntity<AcheteurDTO> createAcheteur(@Valid @RequestBody AcheteurDTO acheteurDTO) {
        AcheteurDTO createdAcheteur = acheteurService.createAcheteur(acheteurDTO);
        return new ResponseEntity<>(createdAcheteur, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AcheteurDTO> updateAcheteur(@PathVariable Long id, @Valid @RequestBody AcheteurDTO acheteurDTO) {
        AcheteurDTO updatedAcheteur = acheteurService.updateAcheteur(id, acheteurDTO);
        return ResponseEntity.ok(updatedAcheteur);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAcheteur(@PathVariable Long id) {
        acheteurService.deleteAcheteur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<AcheteurDTO>> searchAcheteurs(@RequestParam String keyword) {
        List<AcheteurDTO> acheteurs = acheteurService.searchAcheteurs(keyword);
        return ResponseEntity.ok(acheteurs);
    }
}
