package com.example.saed_padriz.dtos;
public class TransformateurDTO {
    private Long id;
    private String nom;
    private String localisation;
    private Long zoneId;
    private String zoneNom;

    // Constructeurs
    public TransformateurDTO() {}

    public TransformateurDTO(Long id, String nom, String localisation, Long zoneId, String zoneNom) {
        this.id = id;
        this.nom = nom;
        this.localisation = localisation;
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

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }

    public String getZoneNom() { return zoneNom; }
    public void setZoneNom(String zoneNom) { this.zoneNom = zoneNom; }
}
