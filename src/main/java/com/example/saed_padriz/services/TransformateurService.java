package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.TransformateurDTO;
import com.example.saed_padriz.entities.Transformateur;

import java.util.List;

public interface TransformateurService {

    TransformateurDTO createTransformateur(TransformateurDTO transformateurDTO);

    TransformateurDTO updateTransformateur(Long id, TransformateurDTO transformateurDTO);

    TransformateurDTO getTransformateurById(Long id);

    List<TransformateurDTO> getAllTransformateurs();

    List<TransformateurDTO> getTransformateursByZone(Long zoneId);

    void deleteTransformateur(Long id);

    boolean transformateurExists(Long id);

    TransformateurDTO convertToDTO(Transformateur transformateur);

    Transformateur convertToEntity(TransformateurDTO transformateurDTO);
}
