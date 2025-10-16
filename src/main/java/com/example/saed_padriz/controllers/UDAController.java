package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.UDADTO;
import com.example.saed_padriz.services.UDAService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/udas")
@CrossOrigin(origins = "http://localhost:4200")
public class UDAController {

    @Autowired
    private UDAService udaService;

    @GetMapping
    public ResponseEntity<List<UDADTO>> getAllUDAs() {
        List<UDADTO> udas = udaService.getAllUDAs();
        return ResponseEntity.ok(udas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UDADTO> getUDAById(@PathVariable Long id) {
        UDADTO uda = udaService.getUDAById(id);
        return ResponseEntity.ok(uda);
    }

    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<UDADTO>> getUDAsByZone(@PathVariable Long zoneId) {
        List<UDADTO> udas = udaService.getUDAsByZone(zoneId);
        return ResponseEntity.ok(udas);
    }

    @PostMapping
    public ResponseEntity<UDADTO> createUDA(@Valid @RequestBody UDADTO udaDTO) {
        UDADTO createdUDA = udaService.createUDA(udaDTO);
        return new ResponseEntity<>(createdUDA, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UDADTO> updateUDA(@PathVariable Long id, @Valid @RequestBody UDADTO udaDTO) {
        UDADTO updatedUDA = udaService.updateUDA(id, udaDTO);
        return ResponseEntity.ok(updatedUDA);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUDA(@PathVariable Long id) {
        udaService.deleteUDA(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<UDADTO>> searchUDAs(@RequestParam String keyword) {
        List<UDADTO> udas = udaService.searchUDAs(keyword);
        return ResponseEntity.ok(udas);
    }

    @GetMapping("/exists/{numeroEnregistrement}")
    public ResponseEntity<Boolean> checkUDAExists(@PathVariable String numeroEnregistrement) {
        boolean exists = udaService.udaExists(numeroEnregistrement);
        return ResponseEntity.ok(exists);
    }
}
