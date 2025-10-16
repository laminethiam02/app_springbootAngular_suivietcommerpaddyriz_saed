package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "acheteurs")
public class Acheteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String contact;

    @Column(nullable = false)
    private String localisation;

    @OneToMany(mappedBy = "acheteur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Commercialisation> commercialisations = new ArrayList<>();

    // Constructeurs
    public Acheteur() {}

    public Acheteur(Long id, String nom, String type, String contact, String localisation) {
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

    public List<Commercialisation> getCommercialisations() { return commercialisations; }
    public void setCommercialisations(List<Commercialisation> commercialisations) { this.commercialisations = commercialisations; }
}
