package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.TransformationDTO;
import com.example.saed_padriz.entities.Transformation;
import com.example.saed_padriz.entities.Transformateur;
import com.example.saed_padriz.entities.Paddy;
import com.example.saed_padriz.repositories.TransformationRepository;
import com.example.saed_padriz.repositories.TransformateurRepository;
import com.example.saed_padriz.repositories.PaddyRepository;
import com.example.saed_padriz.services.TransformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransformationServiceImpl implements TransformationService {

    @Autowired
    private TransformationRepository transformationRepository;

    @Autowired
    private TransformateurRepository transformateurRepository;

    @Autowired
    private PaddyRepository paddyRepository;

    @Override
    public List<TransformationDTO> getAllTransformations() {
        return transformationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TransformationDTO getTransformationById(Long id) {
        Transformation transformation = transformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transformation non trouvée avec id: " + id));
        return convertToDTO(transformation);
    }

    @Override
    public TransformationDTO createTransformation(TransformationDTO transformationDTO) {
        Transformation transformation = new Transformation();
        transformation.setDateTransformation(transformationDTO.getDateTransformation());
        transformation.setQuantitePaddyUtilise(transformationDTO.getQuantitePaddyUtilise());
        transformation.setQuantiteRizBlancObtenu(transformationDTO.getQuantiteRizBlancObtenu());
        transformation.setCoefficientTransformation(transformationDTO.getCoefficientTransformation());
        transformation.setRendement(transformationDTO.getRendement());
        transformation.setObservations(transformationDTO.getObservations());

        if (transformationDTO.getTransformateurId() != null) {
            Transformateur transformateur = transformateurRepository.findById(transformationDTO.getTransformateurId())
                    .orElseThrow(() -> new RuntimeException("Transformateur non trouvé avec id: " + transformationDTO.getTransformateurId()));
            transformation.setTransformateur(transformateur);
        }

        if (transformationDTO.getPaddyId() != null) {
            Paddy paddy = paddyRepository.findById(transformationDTO.getPaddyId())
                    .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + transformationDTO.getPaddyId()));
            transformation.setPaddy(paddy);
        }

        Transformation savedTransformation = transformationRepository.save(transformation);
        return convertToDTO(savedTransformation);
    }

    @Override
    public TransformationDTO updateTransformation(Long id, TransformationDTO transformationDTO) {
        Transformation transformation = transformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transformation non trouvée avec id: " + id));

        transformation.setDateTransformation(transformationDTO.getDateTransformation());
        transformation.setQuantitePaddyUtilise(transformationDTO.getQuantitePaddyUtilise());
        transformation.setQuantiteRizBlancObtenu(transformationDTO.getQuantiteRizBlancObtenu());
        transformation.setCoefficientTransformation(transformationDTO.getCoefficientTransformation());
        transformation.setRendement(transformationDTO.getRendement());
        transformation.setObservations(transformationDTO.getObservations());

        if (transformationDTO.getTransformateurId() != null) {
            Transformateur transformateur = transformateurRepository.findById(transformationDTO.getTransformateurId())
                    .orElseThrow(() -> new RuntimeException("Transformateur non trouvé avec id: " + transformationDTO.getTransformateurId()));
            transformation.setTransformateur(transformateur);
        } else {
            transformation.setTransformateur(null);
        }

        if (transformationDTO.getPaddyId() != null) {
            Paddy paddy = paddyRepository.findById(transformationDTO.getPaddyId())
                    .orElseThrow(() -> new RuntimeException("Paddy non trouvé avec id: " + transformationDTO.getPaddyId()));
            transformation.setPaddy(paddy);
        } else {
            transformation.setPaddy(null);
        }

        Transformation updatedTransformation = transformationRepository.save(transformation);
        return convertToDTO(updatedTransformation);
    }

    @Override
    public void deleteTransformation(Long id) {
        Transformation transformation = transformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transformation non trouvée avec id: " + id));
        transformationRepository.delete(transformation);
    }

    @Override
    public List<TransformationDTO> getTransformationsByTransformateur(Long transformateurId) {
        return transformationRepository.findByTransformateurId(transformateurId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TransformationDTO> searchTransformations(String keyword) {
        return transformationRepository.findByTransformateurNomOrObservationsContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Double getTotalRizBlancByTransformateur(Long transformateurId) {
        return transformationRepository.findTotalRizBlancByTransformateurId(transformateurId);
    }

    private TransformationDTO convertToDTO(Transformation transformation) {
        return new TransformationDTO(
                transformation.getId(),
                transformation.getDateTransformation(),
                transformation.getQuantitePaddyUtilise(),
                transformation.getQuantiteRizBlancObtenu(),
                transformation.getCoefficientTransformation(),
                transformation.getRendement(),
                transformation.getObservations(),
                transformation.getTransformateur() != null ? transformation.getTransformateur().getId() : null,
                transformation.getTransformateur() != null ? transformation.getTransformateur().getNom() : null,
                transformation.getPaddy() != null ? transformation.getPaddy().getId() : null,
                transformation.getRizBlanc() != null ? transformation.getRizBlanc().getId() : null
        );
    }
}
