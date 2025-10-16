package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.TransformateurDTO;
import com.example.saed_padriz.entities.Transformateur;
import com.example.saed_padriz.entities.Zone;
import com.example.saed_padriz.repositories.TransformateurRepository;
import com.example.saed_padriz.repositories.ZoneRepository;
import com.example.saed_padriz.services.TransformateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TransformateurServiceImpl implements TransformateurService {

    @Autowired
    private TransformateurRepository transformateurRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public TransformateurDTO createTransformateur(TransformateurDTO transformateurDTO) {
        if (transformateurRepository.existsByNomAndLocalisation(transformateurDTO.getNom(), transformateurDTO.getLocalisation())) {
            throw new RuntimeException("Un transformateur avec le même nom et localisation existe déjà");
        }

        Transformateur transformateur = convertToEntity(transformateurDTO);
        Transformateur savedTransformateur = transformateurRepository.save(transformateur);
        return convertToDTO(savedTransformateur);
    }

    @Override
    public TransformateurDTO updateTransformateur(Long id, TransformateurDTO transformateurDTO) {
        Transformateur existingTransformateur = transformateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transformateur non trouvé avec l'id: " + id));

        // Vérifier si un autre transformateur a le même nom et localisation
        if (transformateurRepository.existsByNomAndLocalisation(transformateurDTO.getNom(), transformateurDTO.getLocalisation()) &&
                !existingTransformateur.getNom().equals(transformateurDTO.getNom())) {
            throw new RuntimeException("Un autre transformateur avec le même nom et localisation existe déjà");
        }

        existingTransformateur.setNom(transformateurDTO.getNom());
        existingTransformateur.setLocalisation(transformateurDTO.getLocalisation());

        if (transformateurDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(transformateurDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec l'id: " + transformateurDTO.getZoneId()));
            existingTransformateur.setZone(zone);
        }

        Transformateur updatedTransformateur = transformateurRepository.save(existingTransformateur);
        return convertToDTO(updatedTransformateur);
    }

    @Override
    @Transactional(readOnly = true)
    public TransformateurDTO getTransformateurById(Long id) {
        Transformateur transformateur = transformateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transformateur non trouvé avec l'id: " + id));
        return convertToDTO(transformateur);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransformateurDTO> getAllTransformateurs() {
        return transformateurRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransformateurDTO> getTransformateursByZone(Long zoneId) {
        return transformateurRepository.findByZoneId(zoneId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTransformateur(Long id) {
        if (!transformateurRepository.existsById(id)) {
            throw new RuntimeException("Transformateur non trouvé avec l'id: " + id);
        }
        transformateurRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean transformateurExists(Long id) {
        return transformateurRepository.existsById(id);
    }

    @Override
    public TransformateurDTO convertToDTO(Transformateur transformateur) {
        TransformateurDTO dto = new TransformateurDTO();
        dto.setId(transformateur.getId());
        dto.setNom(transformateur.getNom());
        dto.setLocalisation(transformateur.getLocalisation());

        if (transformateur.getZone() != null) {
            dto.setZoneId(transformateur.getZone().getId());
            dto.setZoneNom(transformateur.getZone().getNom());
        }

        return dto;
    }

    @Override
    public Transformateur convertToEntity(TransformateurDTO transformateurDTO) {
        Transformateur transformateur = new Transformateur() {
            // Implémentation concrète pour la classe abstraite
            // Note: Dans la pratique, vous devriez avoir des sous-classes concrètes
        };

        transformateur.setId(transformateurDTO.getId());
        transformateur.setNom(transformateurDTO.getNom());
        transformateur.setLocalisation(transformateurDTO.getLocalisation());

        if (transformateurDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(transformateurDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec l'id: " + transformateurDTO.getZoneId()));
            transformateur.setZone(zone);
        }

        return transformateur;
    }
}
