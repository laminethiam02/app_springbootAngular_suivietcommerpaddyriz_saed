package com.example.saed_padriz.services;

import com.example.saed_padriz.dtos.UDADTO;
import java.util.List;

public interface UDAService {
    List<UDADTO> getAllUDAs();
    UDADTO getUDAById(Long id);
    UDADTO createUDA(UDADTO udaDTO);
    UDADTO updateUDA(Long id, UDADTO udaDTO);
    void deleteUDA(Long id);
    boolean udaExists(String numeroEnregistrement);
    List<UDADTO> searchUDAs(String keyword);
    List<UDADTO> getUDAsByZone(Long zoneId);
}
