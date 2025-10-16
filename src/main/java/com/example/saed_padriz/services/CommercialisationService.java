package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.CommercialisationDTO;
import java.time.LocalDate;
import java.util.List;

public interface CommercialisationService {
    List<CommercialisationDTO> getAllCommercialisations();
    CommercialisationDTO getCommercialisationById(Long id);
    CommercialisationDTO createCommercialisation(CommercialisationDTO commercialisationDTO);
    CommercialisationDTO updateCommercialisation(Long id, CommercialisationDTO commercialisationDTO);
    void deleteCommercialisation(Long id);
    List<CommercialisationDTO> getCommercialisationsByAcheteur(Long acheteurId);
    List<CommercialisationDTO> searchCommercialisations(String keyword);
    Double getTotalVentesByPeriod(LocalDate start, LocalDate end);
}
