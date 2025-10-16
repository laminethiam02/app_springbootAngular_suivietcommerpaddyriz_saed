package com.example.saed_padriz.dtos;
public class ProducteurDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String CIN;
    private String localisation;
    private Long zoneId;
    private String zoneNom;

    // Constructeurs
    public ProducteurDTO() {}

    public ProducteurDTO(Long id, String nom, String prenom, String CIN, String localisation, Long zoneId, String zoneNom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.CIN = CIN;
        this.localisation = localisation;
        this.zoneId = zoneId;
        this.zoneNom = zoneNom;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getCIN() { return CIN; }
    public void setCIN(String CIN) { this.CIN = CIN; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }

    public String getZoneNom() { return zoneNom; }
    public void setZoneNom(String zoneNom) { this.zoneNom = zoneNom; }
}
