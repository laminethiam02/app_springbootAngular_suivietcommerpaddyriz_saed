package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.TransformationDTO;
import com.example.saed_padriz.services.TransformationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transformations")
@CrossOrigin(origins = "http://localhost:4200")
public class TransformationController {

    @Autowired
    private TransformationService transformationService;

    @GetMapping
    public ResponseEntity<List<TransformationDTO>> getAllTransformations() {
        List<TransformationDTO> transformations = transformationService.getAllTransformations();
        return ResponseEntity.ok(transformations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransformationDTO> getTransformationById(@PathVariable Long id) {
        TransformationDTO transformation = transformationService.getTransformationById(id);
        return ResponseEntity.ok(transformation);
    }

    @GetMapping("/transformateur/{transformateurId}")
    public ResponseEntity<List<TransformationDTO>> getTransformationsByTransformateur(@PathVariable Long transformateurId) {
        List<TransformationDTO> transformations = transformationService.getTransformationsByTransformateur(transformateurId);
        return ResponseEntity.ok(transformations);
    }

    @PostMapping
    public ResponseEntity<TransformationDTO> createTransformation(@Valid @RequestBody TransformationDTO transformationDTO) {
        TransformationDTO createdTransformation = transformationService.createTransformation(transformationDTO);
        return new ResponseEntity<>(createdTransformation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransformationDTO> updateTransformation(@PathVariable Long id, @Valid @RequestBody TransformationDTO transformationDTO) {
        TransformationDTO updatedTransformation = transformationService.updateTransformation(id, transformationDTO);
        return ResponseEntity.ok(updatedTransformation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransformation(@PathVariable Long id) {
        transformationService.deleteTransformation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<TransformationDTO>> searchTransformations(@RequestParam String keyword) {
        List<TransformationDTO> transformations = transformationService.searchTransformations(keyword);
        return ResponseEntity.ok(transformations);
    }

    @GetMapping("/transformateur/{transformateurId}/total-rizblanc")
    public ResponseEntity<Double> getTotalRizBlancByTransformateur(@PathVariable Long transformateurId) {
        Double totalRizBlanc = transformationService.getTotalRizBlancByTransformateur(transformateurId);
        return ResponseEntity.ok(totalRizBlanc);
    }
}
