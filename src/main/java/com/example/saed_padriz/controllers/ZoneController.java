package com.example.saed_padriz.controllers;
import com.example.saed_padriz.dtos.ZoneDTO;
import com.example.saed_padriz.services.ZoneService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zones")
@CrossOrigin(origins ="http://localhost:4200")
public class ZoneController {

    @Autowired
    private ZoneService zoneService;

    @GetMapping
    public ResponseEntity<List<ZoneDTO>> getAllZones() {
        List<ZoneDTO> zones = zoneService.getAllZones();
        return ResponseEntity.ok(zones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZoneDTO> getZoneById(@PathVariable Long id) {
        ZoneDTO zone = zoneService.getZoneById(id);
        return ResponseEntity.ok(zone);
    }

    @PostMapping
    public ResponseEntity<ZoneDTO> createZone(@Valid @RequestBody ZoneDTO zoneDTO) {
        ZoneDTO createdZone = zoneService.createZone(zoneDTO);
        return new ResponseEntity<>(createdZone, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZoneDTO> updateZone(@PathVariable Long id, @Valid @RequestBody ZoneDTO zoneDTO) {
        ZoneDTO updatedZone = zoneService.updateZone(id, zoneDTO);
        return ResponseEntity.ok(updatedZone);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZone(@PathVariable Long id) {
        zoneService.deleteZone(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ZoneDTO>> searchZones(@RequestParam String keyword) {
        List<ZoneDTO> zones = zoneService.searchZones(keyword);
        return ResponseEntity.ok(zones);
    }

    @GetMapping("/exists/{code}")
    public ResponseEntity<Boolean> checkZoneExists(@PathVariable String code) {
        boolean exists = zoneService.zoneExists(code);
        return ResponseEntity.ok(exists);
    }
}
