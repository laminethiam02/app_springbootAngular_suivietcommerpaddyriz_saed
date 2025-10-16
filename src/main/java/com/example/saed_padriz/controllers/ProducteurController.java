package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.ProducteurDTO;
import com.example.saed_padriz.services.ProducteurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producteurs")
@CrossOrigin(origins = "http://localhost:4200")
public class ProducteurController {

    @Autowired
    private ProducteurService producteurService;

    @GetMapping
    public ResponseEntity<List<ProducteurDTO>> getAllProducteurs() {
        List<ProducteurDTO> producteurs = producteurService.getAllProducteurs();
        return ResponseEntity.ok(producteurs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProducteurDTO> getProducteurById(@PathVariable Long id) {
        ProducteurDTO producteur = producteurService.getProducteurById(id);
        return ResponseEntity.ok(producteur);
    }

    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<ProducteurDTO>> getProducteursByZone(@PathVariable Long zoneId) {
        List<ProducteurDTO> producteurs = producteurService.getProducteursByZone(zoneId);
        return ResponseEntity.ok(producteurs);
    }

    @PostMapping
    public ResponseEntity<ProducteurDTO> createProducteur(@Valid @RequestBody ProducteurDTO producteurDTO) {
        ProducteurDTO createdProducteur = producteurService.createProducteur(producteurDTO);
        return new ResponseEntity<>(createdProducteur, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProducteurDTO> updateProducteur(@PathVariable Long id, @Valid @RequestBody ProducteurDTO producteurDTO) {
        ProducteurDTO updatedProducteur = producteurService.updateProducteur(id, producteurDTO);
        return ResponseEntity.ok(updatedProducteur);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducteur(@PathVariable Long id) {
        producteurService.deleteProducteur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProducteurDTO>> searchProducteurs(@RequestParam String keyword) {
        List<ProducteurDTO> producteurs = producteurService.searchProducteurs(keyword);
        return ResponseEntity.ok(producteurs);
    }

    @GetMapping("/exists/{cin}")
    public ResponseEntity<Boolean> checkProducteurExists(@PathVariable String cin) {
        boolean exists = producteurService.producteurExists(cin);
        return ResponseEntity.ok(exists);
    }
}
