package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.CommercialisationDTO;
import com.example.saed_padriz.entities.Commercialisation;
import com.example.saed_padriz.entities.Acheteur;
import com.example.saed_padriz.entities.Paddy;
import com.example.saed_padriz.entities.RizBlanc;
import com.example.saed_padriz.repositories.CommercialisationRepository;
import com.example.saed_padriz.repositories.AcheteurRepository;
import com.example.saed_padriz.repositories.PaddyRepository;
import com.example.saed_padriz.repositories.RizBlancRepository;
import com.example.saed_padriz.services.CommercialisationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommercialisationServiceImpl implements CommercialisationService {

    @Autowired
    private CommercialisationRepository commercialisationRepository;

    @Autowired
    private AcheteurRepository acheteurRepository;

    @Autowired
    private PaddyRepository paddyRepository;

    @Autowired
    private RizBlancRepository rizBlancRepository;

    @Override
    public List<CommercialisationDTO> getAllCommercialisations() {
        return commercialisationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CommercialisationDTO getCommercialisationById(Long id) {
        Commercialisation commercialisation = commercialisationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commercialisation non trouvée avec id: " + id));
        return convertToDTO(commercialisation);
    }

    @Override
    public CommercialisationDTO createCommercialisation(CommercialisationDTO commercialisationDTO) {
        Commercialisation commercialisation = new Commercialisation();
        commercialisation.setDateVente(commercialisationDTO.getDateVente());
        commercialisation.setQuantiteVendue(commercialisationDTO.getQuantiteVendue());
        commercialisation.setPrixVente(commercialisationDTO.getPrixVente());
        commercialisation.setModePaiement(commercialisationDTO.getModePaiement());
        commercialisation.setStatut(commercialisationDTO.getStatut());

        if (commercialisationDTO.getAcheteurId() != null) {
            Acheteur acheteur = acheteurRepository.findById(commercialisationDTO.getAcheteurId())
                    .orElseThrow(() -> new RuntimeException("Acheteur non trouvé avec id: " + commercialisationDTO.getAcheteurId()));
            commercialisation.setAcheteur(acheteur);
        }

        if (commercialisationDTO.getPaddyId() != null) {
            Paddy paddy = paddyRepository.findById(commercialisationDTO.getPaddyId())
                    .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + commercialisationDTO.getPaddyId()));
            commercialisation.setPaddy(paddy);
        }

        if (commercialisationDTO.getRizBlancId() != null) {
            RizBlanc rizBlanc = rizBlancRepository.findById(commercialisationDTO.getRizBlancId())
                    .orElseThrow(() -> new RuntimeException("Riz blanc non trouvé avec id: " + commercialisationDTO.getRizBlancId()));
            commercialisation.setRizBlanc(rizBlanc);
        }

        Commercialisation savedCommercialisation = commercialisationRepository.save(commercialisation);
        return convertToDTO(savedCommercialisation);
    }

    @Override
    public CommercialisationDTO updateCommercialisation(Long id, CommercialisationDTO commercialisationDTO) {
        Commercialisation commercialisation = commercialisationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commercialisation non trouvée avec id: " + id));

        commercialisation.setDateVente(commercialisationDTO.getDateVente());
        commercialisation.setQuantiteVendue(commercialisationDTO.getQuantiteVendue());
        commercialisation.setPrixVente(commercialisationDTO.getPrixVente());
        commercialisation.setModePaiement(commercialisationDTO.getModePaiement());
        commercialisation.setStatut(commercialisationDTO.getStatut());

        if (commercialisationDTO.getAcheteurId() != null) {
            Acheteur acheteur = acheteurRepository.findById(commercialisationDTO.getAcheteurId())
                    .orElseThrow(() -> new RuntimeException("Acheteur non trouvé avec id: " + commercialisationDTO.getAcheteurId()));
            commercialisation.setAcheteur(acheteur);
        } else {
            commercialisation.setAcheteur(null);
        }

        if (commercialisationDTO.getPaddyId() != null) {
            Paddy paddy = paddyRepository.findById(commercialisationDTO.getPaddyId())
                    .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + commercialisationDTO.getPaddyId()));
            commercialisation.setPaddy(paddy);
        } else {
            commercialisation.setPaddy(null);
        }

        if (commercialisationDTO.getRizBlancId() != null) {
            RizBlanc rizBlanc = rizBlancRepository.findById(commercialisationDTO.getRizBlancId())
                    .orElseThrow(() -> new RuntimeException("Riz blanc non trouvé avec id: " + commercialisationDTO.getRizBlancId()));
            commercialisation.setRizBlanc(rizBlanc);
        } else {
            commercialisation.setRizBlanc(null);
        }

        Commercialisation updatedCommercialisation = commercialisationRepository.save(commercialisation);
        return convertToDTO(updatedCommercialisation);
    }

    @Override
    public void deleteCommercialisation(Long id) {
        Commercialisation commercialisation = commercialisationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commercialisation non trouvée avec id: " + id));
        commercialisationRepository.delete(commercialisation);
    }

    @Override
    public List<CommercialisationDTO> getCommercialisationsByAcheteur(Long acheteurId) {
        return commercialisationRepository.findByAcheteurId(acheteurId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CommercialisationDTO> searchCommercialisations(String keyword) {
        return commercialisationRepository.findByAcheteurNomOrModePaiementOrStatutContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Double getTotalVentesByPeriod(LocalDate start, LocalDate end) {
        return commercialisationRepository.findTotalVentesByPeriod(start, end);
    }

    private CommercialisationDTO convertToDTO(Commercialisation commercialisation) {
        return new CommercialisationDTO(
                commercialisation.getId(),
                commercialisation.getDateVente(),
                commercialisation.getQuantiteVendue(),
                commercialisation.getPrixVente(),
                commercialisation.getModePaiement(),
                commercialisation.getStatut(),
                commercialisation.getPaddy() != null ? commercialisation.getPaddy().getId() : null,
                commercialisation.getRizBlanc() != null ? commercialisation.getRizBlanc().getId() : null,
                commercialisation.getAcheteur() != null ? commercialisation.getAcheteur().getId() : null,
                commercialisation.getAcheteur() != null ? commercialisation.getAcheteur().getNom() : null
        );
    }
}
