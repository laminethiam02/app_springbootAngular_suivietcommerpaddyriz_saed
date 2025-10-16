package com.example.saed_padriz.services;

import com.example.saed_padriz.dtos.RizerieDTO;
import java.util.List;

public interface RizerieService {
    List<RizerieDTO> getAllRizeries();
    RizerieDTO getRizerieById(Long id);
    RizerieDTO createRizerie(RizerieDTO rizerieDTO);
    RizerieDTO updateRizerie(Long id, RizerieDTO rizerieDTO);
    void deleteRizerie(Long id);
    boolean rizerieExists(String numeroLicence);
    List<RizerieDTO> searchRizeries(String keyword);
    List<RizerieDTO> getRizeriesByZone(Long zoneId);
}
