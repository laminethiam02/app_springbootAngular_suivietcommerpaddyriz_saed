package com.example.saed_padriz.dtos;
import java.math.BigDecimal;

public class RizerieDTO {
    private Long id;
    private String nom;
    private String localisation;
    private String numeroLicence;
    private BigDecimal capacite;
    private Long zoneId;
    private String zoneNom;

    // Constructeurs
    public RizerieDTO() {}

    public RizerieDTO(Long id, String nom, String localisation, String numeroLicence, BigDecimal capacite, Long zoneId, String zoneNom) {
        this.id = id;
        this.nom = nom;
        this.localisation = localisation;
        this.numeroLicence = numeroLicence;
        this.capacite = capacite;
        this.zoneId = zoneId;
        this.zoneNom = zoneNom;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public String getNumeroLicence() { return numeroLicence; }
    public void setNumeroLicence(String numeroLicence) { this.numeroLicence = numeroLicence; }

    public BigDecimal getCapacite() { return capacite; }
    public void setCapacite(BigDecimal capacite) { this.capacite = capacite; }

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }

    public String getZoneNom() { return zoneNom; }
    public void setZoneNom(String zoneNom) { this.zoneNom = zoneNom; }
}
