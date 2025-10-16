package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.RizBlancDTO;
import com.example.saed_padriz.entities.RizBlanc;
import com.example.saed_padriz.entities.Transformation;
import com.example.saed_padriz.repositories.RizBlancRepository;
import com.example.saed_padriz.repositories.TransformationRepository;
import com.example.saed_padriz.services.RizBlancService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RizBlancServiceImpl implements RizBlancService {

    @Autowired
    private RizBlancRepository rizBlancRepository;

    @Autowired
    private TransformationRepository transformationRepository;

    @Override
    public List<RizBlancDTO> getAllRizBlanc() {
        return rizBlancRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RizBlancDTO getRizBlancById(Long id) {
        RizBlanc rizBlanc = rizBlancRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Riz blanc non trouvé avec id: " + id));
        return convertToDTO(rizBlanc);
    }

    @Override
    public RizBlancDTO createRizBlanc(RizBlancDTO rizBlancDTO) {
        RizBlanc rizBlanc = new RizBlanc();
        rizBlanc.setQuantite(rizBlancDTO.getQuantite());
        rizBlanc.setPrixAchat(rizBlancDTO.getPrixAchat());
        rizBlanc.setDateTransformation(rizBlancDTO.getDateTransformation());
        rizBlanc.setQualite(rizBlancDTO.getQualite());
        rizBlanc.setTauxBrisure(rizBlancDTO.getTauxBrisure());

        if (rizBlancDTO.getTransformationId() != null) {
            Transformation transformation = transformationRepository.findById(rizBlancDTO.getTransformationId())
                    .orElseThrow(() -> new RuntimeException("Transformation non trouvée avec id: " + rizBlancDTO.getTransformationId()));
            rizBlanc.setTransformation(transformation);
        }

        RizBlanc savedRizBlanc = rizBlancRepository.save(rizBlanc);
        return convertToDTO(savedRizBlanc);
    }

    @Override
    public RizBlancDTO updateRizBlanc(Long id, RizBlancDTO rizBlancDTO) {
        RizBlanc rizBlanc = rizBlancRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Riz blanc non trouvé avec id: " + id));

        rizBlanc.setQuantite(rizBlancDTO.getQuantite());
        rizBlanc.setPrixAchat(rizBlancDTO.getPrixAchat());
        rizBlanc.setDateTransformation(rizBlancDTO.getDateTransformation());
        rizBlanc.setQualite(rizBlancDTO.getQualite());
        rizBlanc.setTauxBrisure(rizBlancDTO.getTauxBrisure());

        if (rizBlancDTO.getTransformationId() != null) {
            Transformation transformation = transformationRepository.findById(rizBlancDTO.getTransformationId())
                    .orElseThrow(() -> new RuntimeException("Transformation non trouvée avec id: " + rizBlancDTO.getTransformationId()));
            rizBlanc.setTransformation(transformation);
        } else {
            rizBlanc.setTransformation(null);
        }

        RizBlanc updatedRizBlanc = rizBlancRepository.save(rizBlanc);
        return convertToDTO(updatedRizBlanc);
    }

    @Override
    public void deleteRizBlanc(Long id) {
        RizBlanc rizBlanc = rizBlancRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Riz blanc non trouvé avec id: " + id));
        rizBlancRepository.delete(rizBlanc);
    }

    @Override
    public List<RizBlancDTO> searchRizBlanc(String keyword) {
        return rizBlancRepository.findByQualiteContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Double getTotalQuantite() {
        return rizBlancRepository.findTotalQuantite();
    }

    @Override
    public Double getAverageTauxBrisure() {
        return rizBlancRepository.findAverageTauxBrisure();
    }

    private RizBlancDTO convertToDTO(RizBlanc rizBlanc) {
        return new RizBlancDTO(
                rizBlanc.getId(),
                rizBlanc.getQuantite(),
                rizBlanc.getPrixAchat(),
                rizBlanc.getDateTransformation(),
                rizBlanc.getQualite(),
                rizBlanc.getTauxBrisure(),
                rizBlanc.getTransformation() != null ? rizBlanc.getTransformation().getId() : null
        );
    }
}
