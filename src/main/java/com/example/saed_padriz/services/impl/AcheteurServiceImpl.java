package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.AcheteurDTO;
import com.example.saed_padriz.entities.Acheteur;
import com.example.saed_padriz.repositories.AcheteurRepository;
import com.example.saed_padriz.services.AcheteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AcheteurServiceImpl implements AcheteurService {

    @Autowired
    private AcheteurRepository acheteurRepository;

    @Override
    public List<AcheteurDTO> getAllAcheteurs() {
        return acheteurRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AcheteurDTO getAcheteurById(Long id) {
        Acheteur acheteur = acheteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Acheteur non trouvé avec id: " + id));
        return convertToDTO(acheteur);
    }

    @Override
    public AcheteurDTO createAcheteur(AcheteurDTO acheteurDTO) {
        Acheteur acheteur = new Acheteur();
        acheteur.setNom(acheteurDTO.getNom());
        acheteur.setType(acheteurDTO.getType());
        acheteur.setContact(acheteurDTO.getContact());
        acheteur.setLocalisation(acheteurDTO.getLocalisation());

        Acheteur savedAcheteur = acheteurRepository.save(acheteur);
        return convertToDTO(savedAcheteur);
    }

    @Override
    public AcheteurDTO updateAcheteur(Long id, AcheteurDTO acheteurDTO) {
        Acheteur acheteur = acheteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Acheteur non trouvé avec id: " + id));

        acheteur.setNom(acheteurDTO.getNom());
        acheteur.setType(acheteurDTO.getType());
        acheteur.setContact(acheteurDTO.getContact());
        acheteur.setLocalisation(acheteurDTO.getLocalisation());

        Acheteur updatedAcheteur = acheteurRepository.save(acheteur);
        return convertToDTO(updatedAcheteur);
    }

    @Override
    public void deleteAcheteur(Long id) {
        Acheteur acheteur = acheteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Acheteur non trouvé avec id: " + id));
        acheteurRepository.delete(acheteur);
    }

    @Override
    public List<AcheteurDTO> getAcheteursByType(String type) {
        return acheteurRepository.findByType(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AcheteurDTO> searchAcheteurs(String keyword) {
        return acheteurRepository.findByNomOrContactOrLocalisationContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private AcheteurDTO convertToDTO(Acheteur acheteur) {
        return new AcheteurDTO(
                acheteur.getId(),
                acheteur.getNom(),
                acheteur.getType(),
                acheteur.getContact(),
                acheteur.getLocalisation()
        );
    }
}
