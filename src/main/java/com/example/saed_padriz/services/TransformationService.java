package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.TransformationDTO;
import java.util.List;

public interface TransformationService {
    List<TransformationDTO> getAllTransformations();
    TransformationDTO getTransformationById(Long id);
    TransformationDTO createTransformation(TransformationDTO transformationDTO);
    TransformationDTO updateTransformation(Long id, TransformationDTO transformationDTO);
    void deleteTransformation(Long id);
    List<TransformationDTO> getTransformationsByTransformateur(Long transformateurId);
    List<TransformationDTO> searchTransformations(String keyword);
    Double getTotalRizBlancByTransformateur(Long transformateurId);
}
