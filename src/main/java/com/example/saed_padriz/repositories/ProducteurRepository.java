package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Producteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProducteurRepository extends JpaRepository<Producteur, Long> {
    Optional<Producteur> findByCIN(String CIN);
    List<Producteur> findByZoneId(Long zoneId);
    boolean existsByCIN(String CIN);

    @Query("SELECT p FROM Producteur p WHERE p.nom LIKE %:keyword% OR p.prenom LIKE %:keyword% OR p.CIN LIKE %:keyword%")
    List<Producteur> findByNomOrPrenomOrCINContaining(String keyword);

    List<Producteur> findByLocalisation(String localisation);
}
