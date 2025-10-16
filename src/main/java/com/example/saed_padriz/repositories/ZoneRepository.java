package com.example.saed_padriz.repositories;
import com.example.saed_padriz.entities.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ZoneRepository extends JpaRepository<Zone, Long> {
    Optional<Zone> findByCode(String code);
    Optional<Zone> findByNom(String nom);
    boolean existsByCode(String code);
    boolean existsByNom(String nom);

    @Query("SELECT z FROM Zone z WHERE z.nom LIKE %:keyword% OR z.code LIKE %:keyword%")
    List<Zone> findByNomOrCodeContaining(String keyword);
}
