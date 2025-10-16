package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Transformateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransformateurRepository extends JpaRepository<Transformateur, Long> {

    List<Transformateur> findByZoneId(Long zoneId);

    List<Transformateur> findByNomContainingIgnoreCase(String nom);

    Optional<Transformateur> findByNomAndLocalisation(String nom, String localisation);

    @Query("SELECT t FROM Transformateur t WHERE t.zone.nom = :zoneNom")
    List<Transformateur> findByZoneNom(@Param("zoneNom") String zoneNom);

    boolean existsByNomAndLocalisation(String nom, String localisation);
}
