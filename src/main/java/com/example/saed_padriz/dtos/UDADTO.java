package com.example.saed_padriz.dtos;

public class UDADTO {
    private Long id;
    private String nom;
    private String localisation;
    private String numeroEnregistrement;
    private String nomPresident;
    private Integer nombreMembres;
    private Long zoneId;
    private String zoneNom;

    // Constructeurs
    public UDADTO() {}

    public UDADTO(Long id, String nom, String localisation, String numeroEnregistrement, String nomPresident, Integer nombreMembres, Long zoneId, String zoneNom) {
        this.id = id;
        this.nom = nom;
        this.localisation = localisation;
        this.numeroEnregistrement = numeroEnregistrement;
        this.nomPresident = nomPresident;
        this.nombreMembres = nombreMembres;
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

    public String getNumeroEnregistrement() { return numeroEnregistrement; }
    public void setNumeroEnregistrement(String numeroEnregistrement) { this.numeroEnregistrement = numeroEnregistrement; }

    public String getNomPresident() { return nomPresident; }
    public void setNomPresident(String nomPresident) { this.nomPresident = nomPresident; }

    public Integer getNombreMembres() { return nombreMembres; }
    public void setNombreMembres(Integer nombreMembres) { this.nombreMembres = nombreMembres; }

    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }

    public String getZoneNom() { return zoneNom; }
    public void setZoneNom(String zoneNom) { this.zoneNom = zoneNom; }
}
