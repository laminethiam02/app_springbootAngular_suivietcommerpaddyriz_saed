package com.example.saed_padriz.services;

import com.example.saed_padriz.dtos.AcheteurDTO;
import java.util.List;

public interface AcheteurService {
    List<AcheteurDTO> getAllAcheteurs();
    AcheteurDTO getAcheteurById(Long id);
    AcheteurDTO createAcheteur(AcheteurDTO acheteurDTO);
    AcheteurDTO updateAcheteur(Long id, AcheteurDTO acheteurDTO);
    void deleteAcheteur(Long id);
    List<AcheteurDTO> getAcheteursByType(String type);
    List<AcheteurDTO> searchAcheteurs(String keyword);
}
