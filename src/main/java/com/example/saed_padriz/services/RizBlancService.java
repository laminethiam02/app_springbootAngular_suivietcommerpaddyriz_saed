package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.RizBlancDTO;
import java.util.List;

public interface RizBlancService {
    List<RizBlancDTO> getAllRizBlanc();
    RizBlancDTO getRizBlancById(Long id);
    RizBlancDTO createRizBlanc(RizBlancDTO rizBlancDTO);
    RizBlancDTO updateRizBlanc(Long id, RizBlancDTO rizBlancDTO);
    void deleteRizBlanc(Long id);
    List<RizBlancDTO> searchRizBlanc(String keyword);
    Double getTotalQuantite();
    Double getAverageTauxBrisure();
}
