package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.TransformateurDTO;
import com.example.saed_padriz.services.TransformateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/transformateurs")
@CrossOrigin(origins = "http://localhost:4200")
public class TransformateurController {

    @Autowired
    private TransformateurService transformateurService;

    @PostMapping
    public ResponseEntity<TransformateurDTO> createTransformateur(@Valid @RequestBody TransformateurDTO transformateurDTO) {
        TransformateurDTO createdTransformateur = transformateurService.createTransformateur(transformateurDTO);
        return new ResponseEntity<>(createdTransformateur, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransformateurDTO> updateTransformateur(
            @PathVariable Long id,
            @Valid @RequestBody TransformateurDTO transformateurDTO) {
        TransformateurDTO updatedTransformateur = transformateurService.updateTransformateur(id, transformateurDTO);
        return ResponseEntity.ok(updatedTransformateur);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransformateurDTO> getTransformateurById(@PathVariable Long id) {
        TransformateurDTO transformateurDTO = transformateurService.getTransformateurById(id);
        return ResponseEntity.ok(transformateurDTO);
    }

    @GetMapping
    public ResponseEntity<List<TransformateurDTO>> getAllTransformateurs() {
        List<TransformateurDTO> transformateurs = transformateurService.getAllTransformateurs();
        return ResponseEntity.ok(transformateurs);
    }

    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<TransformateurDTO>> getTransformateursByZone(@PathVariable Long zoneId) {
        List<TransformateurDTO> transformateurs = transformateurService.getTransformateursByZone(zoneId);
        return ResponseEntity.ok(transformateurs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransformateur(@PathVariable Long id) {
        transformateurService.deleteTransformateur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> checkTransformateurExists(@PathVariable Long id) {
        boolean exists = transformateurService.transformateurExists(id);
        return ResponseEntity.ok(exists);
    }
}
