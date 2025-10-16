package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.PaddyDTO;
import java.util.List;

public interface PaddyService {
    List<PaddyDTO> getAllPaddies();
    PaddyDTO getPaddyById(Long id);
    PaddyDTO createPaddy(PaddyDTO paddyDTO);
    PaddyDTO updatePaddy(Long id, PaddyDTO paddyDTO);
    void deletePaddy(Long id);
    List<PaddyDTO> getPaddiesByProducteur(Long producteurId);
    List<PaddyDTO> searchPaddies(String keyword);
    Double getTotalQuantiteByZone(Long zoneId);
}
