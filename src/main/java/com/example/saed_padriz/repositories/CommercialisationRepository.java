package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Commercialisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface CommercialisationRepository extends JpaRepository<Commercialisation, Long> {
    List<Commercialisation> findByAcheteurId(Long acheteurId);
    List<Commercialisation> findByPaddyId(Long paddyId);
    List<Commercialisation> findByRizBlancId(Long rizBlancId);
    List<Commercialisation> findByDateVenteBetween(LocalDate start, LocalDate end);
    List<Commercialisation> findByStatut(String statut);

    @Query("SELECT c FROM Commercialisation c WHERE c.acheteur.nom LIKE %:keyword% OR c.modePaiement LIKE %:keyword% OR c.statut LIKE %:keyword%")
    List<Commercialisation> findByAcheteurNomOrModePaiementOrStatutContaining(String keyword);

    @Query("SELECT SUM(c.quantiteVendue * c.prixVente) FROM Commercialisation c WHERE c.dateVente BETWEEN :start AND :end")
    Double findTotalVentesByPeriod(LocalDate start, LocalDate end);
}
