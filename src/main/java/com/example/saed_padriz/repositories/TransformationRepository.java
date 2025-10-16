package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Transformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransformationRepository extends JpaRepository<Transformation, Long> {
    List<Transformation> findByTransformateurId(Long transformateurId);
    List<Transformation> findByPaddyId(Long paddyId);
    List<Transformation> findByDateTransformationBetween(LocalDate start, LocalDate end);

    @Query("SELECT t FROM Transformation t WHERE t.transformateur.nom LIKE %:keyword% OR t.observations LIKE %:keyword%")
    List<Transformation> findByTransformateurNomOrObservationsContaining(String keyword);

    @Query("SELECT SUM(t.quantiteRizBlancObtenu) FROM Transformation t WHERE t.transformateur.id = :transformateurId")
    Double findTotalRizBlancByTransformateurId(Long transformateurId);
}
