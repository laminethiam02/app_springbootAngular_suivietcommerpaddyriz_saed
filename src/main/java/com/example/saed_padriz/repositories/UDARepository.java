package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.UDA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UDARepository extends JpaRepository<UDA, Long> {
    Optional<UDA> findByNumeroEnregistrement(String numeroEnregistrement);
    boolean existsByNumeroEnregistrement(String numeroEnregistrement);

    @Query("SELECT u FROM UDA u WHERE u.nom LIKE %:keyword% OR u.numeroEnregistrement LIKE %:keyword% OR u.nomPresident LIKE %:keyword%")
    List<UDA> findByNomOrNumeroEnregistrementOrNomPresidentContaining(String keyword);

    List<UDA> findByZoneId(Long zoneId);
}
