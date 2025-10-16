package com.example.saed_padriz.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "rizeries")
@PrimaryKeyJoinColumn(name = "transformateur_id")
public class Rizerie extends Transformateur {
    @Column(name = "numero_licence", nullable = false, unique = true)
    private String numeroLicence;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal capacite;

    // Constructeurs
    public Rizerie() {}

    public Rizerie(Long id, String nom, String localisation, Zone zone, String numeroLicence, BigDecimal capacite) {
        super(id, nom, localisation, zone);
        this.numeroLicence = numeroLicence;
        this.capacite = capacite;
    }

    // Getters et Setters
    public String getNumeroLicence() { return numeroLicence; }
    public void setNumeroLicence(String numeroLicence) { this.numeroLicence = numeroLicence; }

    public BigDecimal getCapacite() { return capacite; }
    public void setCapacite(BigDecimal capacite) { this.capacite = capacite; }
}
