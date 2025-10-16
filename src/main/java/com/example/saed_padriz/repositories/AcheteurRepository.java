package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Acheteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AcheteurRepository extends JpaRepository<Acheteur, Long> {
    List<Acheteur> findByType(String type);

    @Query("SELECT a FROM Acheteur a WHERE a.nom LIKE %:keyword% OR a.contact LIKE %:keyword% OR a.localisation LIKE %:keyword%")
    List<Acheteur> findByNomOrContactOrLocalisationContaining(String keyword);

    List<Acheteur> findByLocalisation(String localisation);
}
