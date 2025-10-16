package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.RizerieDTO;
import com.example.saed_padriz.services.RizerieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rizeries")
@CrossOrigin(origins = "http://localhost:4200")
public class RizerieController {

    @Autowired
    private RizerieService rizerieService;

    @GetMapping
    public ResponseEntity<List<RizerieDTO>> getAllRizeries() {
        List<RizerieDTO> rizeries = rizerieService.getAllRizeries();
        return ResponseEntity.ok(rizeries);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RizerieDTO> getRizerieById(@PathVariable Long id) {
        RizerieDTO rizerie = rizerieService.getRizerieById(id);
        return ResponseEntity.ok(rizerie);
    }

    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<RizerieDTO>> getRizeriesByZone(@PathVariable Long zoneId) {
        List<RizerieDTO> rizeries = rizerieService.getRizeriesByZone(zoneId);
        return ResponseEntity.ok(rizeries);
    }

    @PostMapping
    public ResponseEntity<RizerieDTO> createRizerie(@Valid @RequestBody RizerieDTO rizerieDTO) {
        RizerieDTO createdRizerie = rizerieService.createRizerie(rizerieDTO);
        return new ResponseEntity<>(createdRizerie, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RizerieDTO> updateRizerie(@PathVariable Long id, @Valid @RequestBody RizerieDTO rizerieDTO) {
        RizerieDTO updatedRizerie = rizerieService.updateRizerie(id, rizerieDTO);
        return ResponseEntity.ok(updatedRizerie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRizerie(@PathVariable Long id) {
        rizerieService.deleteRizerie(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<RizerieDTO>> searchRizeries(@RequestParam String keyword) {
        List<RizerieDTO> rizeries = rizerieService.searchRizeries(keyword);
        return ResponseEntity.ok(rizeries);
    }

    @GetMapping("/exists/{numeroLicence}")
    public ResponseEntity<Boolean> checkRizerieExists(@PathVariable String numeroLicence) {
        boolean exists = rizerieService.rizerieExists(numeroLicence);
        return ResponseEntity.ok(exists);
    }
}
