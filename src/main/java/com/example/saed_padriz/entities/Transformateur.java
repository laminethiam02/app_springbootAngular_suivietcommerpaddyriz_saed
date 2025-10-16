package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "transformateurs")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Transformateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String localisation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zone_id")
    private Zone zone;

    @OneToMany(mappedBy = "transformateur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transformation> transformations = new ArrayList<>();

    // Constructeurs
    public Transformateur() {}

    public Transformateur(Long id, String nom, String localisation, Zone zone) {
        this.id = id;
        this.nom = nom;
        this.localisation = localisation;
        this.zone = zone;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public Zone getZone() { return zone; }
    public void setZone(Zone zone) { this.zone = zone; }

    public List<Transformation> getTransformations() { return transformations; }
    public void setTransformations(List<Transformation> transformations) { this.transformations = transformations; }
}
