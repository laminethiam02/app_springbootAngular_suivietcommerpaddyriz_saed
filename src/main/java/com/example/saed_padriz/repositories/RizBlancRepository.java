package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.RizBlanc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RizBlancRepository extends JpaRepository<RizBlanc, Long> {
    List<RizBlanc> findByQualite(String qualite);
    List<RizBlanc> findByDateTransformationBetween(LocalDate start, LocalDate end);

    @Query("SELECT r FROM RizBlanc r WHERE r.qualite LIKE %:keyword%")
    List<RizBlanc> findByQualiteContaining(String keyword);

    @Query("SELECT SUM(r.quantite) FROM RizBlanc r")
    Double findTotalQuantite();

    @Query("SELECT AVG(r.tauxBrisure) FROM RizBlanc r")
    Double findAverageTauxBrisure();
}
