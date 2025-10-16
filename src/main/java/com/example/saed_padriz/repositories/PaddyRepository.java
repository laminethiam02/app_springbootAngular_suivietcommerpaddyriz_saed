package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Paddy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaddyRepository extends JpaRepository<Paddy, Long> {
    List<Paddy> findByProducteurId(Long producteurId);
    List<Paddy> findByQualite(String qualite);
    List<Paddy> findByDateProductionBetween(LocalDate start, LocalDate end);

    @Query("SELECT p FROM Paddy p WHERE p.producteur.nom LIKE %:keyword% OR p.qualite LIKE %:keyword%")
    List<Paddy> findByProducteurNomOrQualiteContaining(String keyword);

    @Query("SELECT SUM(p.quantite) FROM Paddy p WHERE p.producteur.zone.id = :zoneId")
    Double findTotalQuantiteByZoneId(Long zoneId);
}
