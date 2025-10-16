package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Rizerie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RizerieRepository extends JpaRepository<Rizerie, Long> {
    Optional<Rizerie> findByNumeroLicence(String numeroLicence);
    boolean existsByNumeroLicence(String numeroLicence);

    @Query("SELECT r FROM Rizerie r WHERE r.nom LIKE %:keyword% OR r.numeroLicence LIKE %:keyword%")
    List<Rizerie> findByNomOrNumeroLicenceContaining(String keyword);

    List<Rizerie> findByZoneId(Long zoneId);
}
