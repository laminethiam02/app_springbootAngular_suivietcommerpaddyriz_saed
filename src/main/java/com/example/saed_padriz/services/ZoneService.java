package com.example.saed_padriz.services;

import com.example.saed_padriz.dtos.ZoneDTO;
import java.util.List;

public interface ZoneService {
    List<ZoneDTO> getAllZones();
    ZoneDTO getZoneById(Long id);
    ZoneDTO createZone(ZoneDTO zoneDTO);
    ZoneDTO updateZone(Long id, ZoneDTO zoneDTO);
    void deleteZone(Long id);
    boolean zoneExists(String code);
    List<ZoneDTO> searchZones(String keyword);
}
