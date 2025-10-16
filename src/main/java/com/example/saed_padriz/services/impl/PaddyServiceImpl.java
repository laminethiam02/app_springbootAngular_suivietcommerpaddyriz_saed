package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.PaddyDTO;
import com.example.saed_padriz.entities.Paddy;
import com.example.saed_padriz.entities.Producteur;
import com.example.saed_padriz.repositories.PaddyRepository;
import com.example.saed_padriz.repositories.ProducteurRepository;
import com.example.saed_padriz.services.PaddyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaddyServiceImpl implements PaddyService {

    @Autowired
    private PaddyRepository paddyRepository;

    @Autowired
    private ProducteurRepository producteurRepository;

    @Override
    public List<PaddyDTO> getAllPaddies() {
        return paddyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PaddyDTO getPaddyById(Long id) {
        Paddy paddy = paddyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + id));
        return convertToDTO(paddy);
    }

    @Override
    public PaddyDTO createPaddy(PaddyDTO paddyDTO) {
        Paddy paddy = new Paddy();
        paddy.setQuantite(paddyDTO.getQuantite());
        paddy.setPrixAchat(paddyDTO.getPrixAchat());
        paddy.setDateProduction(paddyDTO.getDateProduction());
        paddy.setQualite(paddyDTO.getQualite());
        paddy.setHumidite(paddyDTO.getHumidite());

        if (paddyDTO.getProducteurId() != null) {
            Producteur producteur = producteurRepository.findById(paddyDTO.getProducteurId())
                    .orElseThrow(() -> new RuntimeException("Producteur non trouvé avec id: " + paddyDTO.getProducteurId()));
            paddy.setProducteur(producteur);
        }

        Paddy savedPaddy = paddyRepository.save(paddy);
        return convertToDTO(savedPaddy);
    }

    @Override
    public PaddyDTO updatePaddy(Long id, PaddyDTO paddyDTO) {
        Paddy paddy = paddyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + id));

        paddy.setQuantite(paddyDTO.getQuantite());
        paddy.setPrixAchat(paddyDTO.getPrixAchat());
        paddy.setDateProduction(paddyDTO.getDateProduction());
        paddy.setQualite(paddyDTO.getQualite());
        paddy.setHumidite(paddyDTO.getHumidite());

        if (paddyDTO.getProducteurId() != null) {
            Producteur producteur = producteurRepository.findById(paddyDTO.getProducteurId())
                    .orElseThrow(() -> new RuntimeException("Producteur non trouvé avec id: " + paddyDTO.getProducteurId()));
            paddy.setProducteur(producteur);
        } else {
            paddy.setProducteur(null);
        }

        Paddy updatedPaddy = paddyRepository.save(paddy);
        return convertToDTO(updatedPaddy);
    }

    @Override
    public void deletePaddy(Long id) {
        Paddy paddy = paddyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + id));
        paddyRepository.delete(paddy);
    }

    @Override
    public List<PaddyDTO> getPaddiesByProducteur(Long producteurId) {
        return paddyRepository.findByProducteurId(producteurId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PaddyDTO> searchPaddies(String keyword) {
        return paddyRepository.findByProducteurNomOrQualiteContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Double getTotalQuantiteByZone(Long zoneId) {
        return paddyRepository.findTotalQuantiteByZoneId(zoneId);
    }

    private PaddyDTO convertToDTO(Paddy paddy) {
        return new PaddyDTO(
                paddy.getId(),
                paddy.getQuantite(),
                paddy.getPrixAchat(),
                paddy.getDateProduction(),
                paddy.getQualite(),
                paddy.getHumidite(),
                paddy.getProducteur() != null ? paddy.getProducteur().getId() : null,
                paddy.getProducteur() != null ? paddy.getProducteur().getNom() + " " + paddy.getProducteur().getPrenom() : null
        );
    }
}
