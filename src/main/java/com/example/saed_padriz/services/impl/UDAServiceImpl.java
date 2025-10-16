package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.UDADTO;
import com.example.saed_padriz.entities.UDA;
import com.example.saed_padriz.entities.Zone;
import com.example.saed_padriz.repositories.UDARepository;
import com.example.saed_padriz.repositories.ZoneRepository;
import com.example.saed_padriz.services.UDAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UDAServiceImpl implements UDAService {

    @Autowired
    private UDARepository udaRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public List<UDADTO> getAllUDAs() {
        return udaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UDADTO getUDAById(Long id) {
        UDA uda = udaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("UDA non trouvée avec id: " + id));
        return convertToDTO(uda);
    }

    @Override
    public UDADTO createUDA(UDADTO udaDTO) {
        if (udaExists(udaDTO.getNumeroEnregistrement())) {
            throw new RuntimeException("Une UDA avec ce numéro d'enregistrement existe déjà");
        }

        UDA uda = new UDA();
        uda.setNom(udaDTO.getNom());
        uda.setLocalisation(udaDTO.getLocalisation());
        uda.setNumeroEnregistrement(udaDTO.getNumeroEnregistrement());
        uda.setNomPresident(udaDTO.getNomPresident());
        uda.setNombreMembres(udaDTO.getNombreMembres());

        if (udaDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(udaDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + udaDTO.getZoneId()));
            uda.setZone(zone);
        }

        UDA savedUDA = udaRepository.save(uda);
        return convertToDTO(savedUDA);
    }

    @Override
    public UDADTO updateUDA(Long id, UDADTO udaDTO) {
        UDA uda = udaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("UDA non trouvée avec id: " + id));

        if (!uda.getNumeroEnregistrement().equals(udaDTO.getNumeroEnregistrement()) && udaExists(udaDTO.getNumeroEnregistrement())) {
            throw new RuntimeException("Une UDA avec ce numéro d'enregistrement existe déjà");
        }

        uda.setNom(udaDTO.getNom());
        uda.setLocalisation(udaDTO.getLocalisation());
        uda.setNumeroEnregistrement(udaDTO.getNumeroEnregistrement());
        uda.setNomPresident(udaDTO.getNomPresident());
        uda.setNombreMembres(udaDTO.getNombreMembres());

        if (udaDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(udaDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + udaDTO.getZoneId()));
            uda.setZone(zone);
        } else {
            uda.setZone(null);
        }

        UDA updatedUDA = udaRepository.save(uda);
        return convertToDTO(updatedUDA);
    }

    @Override
    public void deleteUDA(Long id) {
        UDA uda = udaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("UDA non trouvée avec id: " + id));
        udaRepository.delete(uda);
    }

    @Override
    public boolean udaExists(String numeroEnregistrement) {
        return udaRepository.existsByNumeroEnregistrement(numeroEnregistrement);
    }

    @Override
    public List<UDADTO> searchUDAs(String keyword) {
        return udaRepository.findByNomOrNumeroEnregistrementOrNomPresidentContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<UDADTO> getUDAsByZone(Long zoneId) {
        return udaRepository.findByZoneId(zoneId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private UDADTO convertToDTO(UDA uda) {
        return new UDADTO(
                uda.getId(),
                uda.getNom(),
                uda.getLocalisation(),
                uda.getNumeroEnregistrement(),
                uda.getNomPresident(),
                uda.getNombreMembres(),
                uda.getZone() != null ? uda.getZone().getId() : null,
                uda.getZone() != null ? uda.getZone().getNom() : null
        );
    }
}
