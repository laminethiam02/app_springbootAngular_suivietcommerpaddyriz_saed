package com.example.saed_padriz.controllers;
import  com.example.saed_padriz.dtos.RizBlancDTO;
import  com.example.saed_padriz.services.RizBlancService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rizblanc")
@CrossOrigin(origins = "http://localhost:4200")
public class RizBlancController {

    @Autowired
    private RizBlancService rizBlancService;

    @GetMapping
    public ResponseEntity<List<RizBlancDTO>> getAllRizBlanc() {
        List<RizBlancDTO> rizBlancList = rizBlancService.getAllRizBlanc();
        return ResponseEntity.ok(rizBlancList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RizBlancDTO> getRizBlancById(@PathVariable Long id) {
        RizBlancDTO rizBlanc = rizBlancService.getRizBlancById(id);
        return ResponseEntity.ok(rizBlanc);
    }

    @PostMapping
    public ResponseEntity<RizBlancDTO> createRizBlanc(@Valid @RequestBody RizBlancDTO rizBlancDTO) {
        RizBlancDTO createdRizBlanc = rizBlancService.createRizBlanc(rizBlancDTO);
        return new ResponseEntity<>(createdRizBlanc, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RizBlancDTO> updateRizBlanc(@PathVariable Long id, @Valid @RequestBody RizBlancDTO rizBlancDTO) {
        RizBlancDTO updatedRizBlanc = rizBlancService.updateRizBlanc(id, rizBlancDTO);
        return ResponseEntity.ok(updatedRizBlanc);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRizBlanc(@PathVariable Long id) {
        rizBlancService.deleteRizBlanc(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<RizBlancDTO>> searchRizBlanc(@RequestParam String keyword) {
        List<RizBlancDTO> rizBlancList = rizBlancService.searchRizBlanc(keyword);
        return ResponseEntity.ok(rizBlancList);
    }

    @GetMapping("/total-quantite")
    public ResponseEntity<Double> getTotalQuantite() {
        Double totalQuantite = rizBlancService.getTotalQuantite();
        return ResponseEntity.ok(totalQuantite);
    }

    @GetMapping("/average-taux-brisure")
    public ResponseEntity<Double> getAverageTauxBrisure() {
        Double averageTauxBrisure = rizBlancService.getAverageTauxBrisure();
        return ResponseEntity.ok(averageTauxBrisure);
    }
}
