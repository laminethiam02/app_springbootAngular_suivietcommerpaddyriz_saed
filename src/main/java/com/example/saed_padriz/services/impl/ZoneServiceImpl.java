package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.ZoneDTO;
import com.example.saed_padriz.entities.Zone;
import com.example.saed_padriz.repositories.ZoneRepository;
import com.example.saed_padriz.services.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ZoneServiceImpl implements ZoneService {

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public List<ZoneDTO> getAllZones() {
        return zoneRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ZoneDTO getZoneById(Long id) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + id));
        return convertToDTO(zone);
    }

    @Override
    public ZoneDTO createZone(ZoneDTO zoneDTO) {
        if (zoneExists(zoneDTO.getCode())) {
            throw new RuntimeException("Une zone avec ce code existe déjà");
        }

        Zone zone = new Zone();
        zone.setCode(zoneDTO.getCode());
        zone.setNom(zoneDTO.getNom());
        zone.setSuperficieTotale(zoneDTO.getSuperficieTotale());

        Zone savedZone = zoneRepository.save(zone);
        return convertToDTO(savedZone);
    }

    @Override
    public ZoneDTO updateZone(Long id, ZoneDTO zoneDTO) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + id));

        if (!zone.getCode().equals(zoneDTO.getCode()) && zoneExists(zoneDTO.getCode())) {
            throw new RuntimeException("Une zone avec ce code existe déjà");
        }

        zone.setCode(zoneDTO.getCode());
        zone.setNom(zoneDTO.getNom());
        zone.setSuperficieTotale(zoneDTO.getSuperficieTotale());

        Zone updatedZone = zoneRepository.save(zone);
        return convertToDTO(updatedZone);
    }

    @Override
    public void deleteZone(Long id) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + id));
        zoneRepository.delete(zone);
    }

    @Override
    public boolean zoneExists(String code) {
        return zoneRepository.existsByCode(code);
    }

    @Override
    public List<ZoneDTO> searchZones(String keyword) {
        return zoneRepository.findByNomOrCodeContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ZoneDTO convertToDTO(Zone zone) {
        return new ZoneDTO(
                zone.getId(),
                zone.getCode(),
                zone.getNom(),
                zone.getSuperficieTotale()
        );
    }
}
