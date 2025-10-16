package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.RizerieDTO;
import com.example.saed_padriz.entities.Rizerie;
import com.example.saed_padriz.entities.Zone;
import com.example.saed_padriz.repositories.RizerieRepository;
import com.example.saed_padriz.repositories.ZoneRepository;
import com.example.saed_padriz.services.RizerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RizerieServiceImpl implements RizerieService {

    @Autowired
    private RizerieRepository rizerieRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public List<RizerieDTO> getAllRizeries() {
        return rizerieRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RizerieDTO getRizerieById(Long id) {
        Rizerie rizerie = rizerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rizerie non trouvée avec id: " + id));
        return convertToDTO(rizerie);
    }

    @Override
    public RizerieDTO createRizerie(RizerieDTO rizerieDTO) {
        if (rizerieExists(rizerieDTO.getNumeroLicence())) {
            throw new RuntimeException("Une rizerie avec ce numéro de licence existe déjà");
        }

        Rizerie rizerie = new Rizerie();
        rizerie.setNom(rizerieDTO.getNom());
        rizerie.setLocalisation(rizerieDTO.getLocalisation());
        rizerie.setNumeroLicence(rizerieDTO.getNumeroLicence());
        rizerie.setCapacite(rizerieDTO.getCapacite());

        if (rizerieDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(rizerieDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + rizerieDTO.getZoneId()));
            rizerie.setZone(zone);
        }

        Rizerie savedRizerie = rizerieRepository.save(rizerie);
        return convertToDTO(savedRizerie);
    }

    @Override
    public RizerieDTO updateRizerie(Long id, RizerieDTO rizerieDTO) {
        Rizerie rizerie = rizerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rizerie non trouvée avec id: " + id));

        if (!rizerie.getNumeroLicence().equals(rizerieDTO.getNumeroLicence()) && rizerieExists(rizerieDTO.getNumeroLicence())) {
            throw new RuntimeException("Une rizerie avec ce numéro de licence existe déjà");
        }

        rizerie.setNom(rizerieDTO.getNom());
        rizerie.setLocalisation(rizerieDTO.getLocalisation());
        rizerie.setNumeroLicence(rizerieDTO.getNumeroLicence());
        rizerie.setCapacite(rizerieDTO.getCapacite());

        if (rizerieDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(rizerieDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + rizerieDTO.getZoneId()));
            rizerie.setZone(zone);
        } else {
            rizerie.setZone(null);
        }

        Rizerie updatedRizerie = rizerieRepository.save(rizerie);
        return convertToDTO(updatedRizerie);
    }

    @Override
    public void deleteRizerie(Long id) {
        Rizerie rizerie = rizerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rizerie non trouvée avec id: " + id));
        rizerieRepository.delete(rizerie);
    }

    @Override
    public boolean rizerieExists(String numeroLicence) {
        return rizerieRepository.existsByNumeroLicence(numeroLicence);
    }

    @Override
    public List<RizerieDTO> searchRizeries(String keyword) {
        return rizerieRepository.findByNomOrNumeroLicenceContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RizerieDTO> getRizeriesByZone(Long zoneId) {
        return rizerieRepository.findByZoneId(zoneId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private RizerieDTO convertToDTO(Rizerie rizerie) {
        return new RizerieDTO(
                rizerie.getId(),
                rizerie.getNom(),
                rizerie.getLocalisation(),
                rizerie.getNumeroLicence(),
                rizerie.getCapacite(),
                rizerie.getZone() != null ? rizerie.getZone().getId() : null,
                rizerie.getZone() != null ? rizerie.getZone().getNom() : null
        );
    }
}
