package com.example.saed_padriz.dtos;
public class AcheteurDTO {
    private Long id;
    private String nom;
    private String type;
    private String contact;
    private String localisation;

    // Constructeurs
    public AcheteurDTO() {}

    public AcheteurDTO(Long id, String nom, String type, String contact, String localisation) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.contact = contact;
        this.localisation = localisation;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }
}
