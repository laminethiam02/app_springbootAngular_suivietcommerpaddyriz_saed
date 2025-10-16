package com.example.saed_padriz.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "zones")
public class Zone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String nom;

    @Column(name = "superficie_totale", nullable = false, precision = 10, scale = 2)
    private BigDecimal superficieTotale;

    @OneToMany(mappedBy = "zone", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Producteur> producteurs = new ArrayList<>();

    @OneToMany(mappedBy = "zone", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transformateur> transformateurs = new ArrayList<>();

    // Constructeurs
    public Zone() {}

    public Zone(Long id, String code, String nom, BigDecimal superficieTotale) {
        this.id = id;
        this.code = code;
        this.nom = nom;
        this.superficieTotale = superficieTotale;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public BigDecimal getSuperficieTotale() { return superficieTotale; }
    public void setSuperficieTotale(BigDecimal superficieTotale) { this.superficieTotale = superficieTotale; }

    public List<Producteur> getProducteurs() { return producteurs; }
    public void setProducteurs(List<Producteur> producteurs) { this.producteurs = producteurs; }

    public List<Transformateur> getTransformateurs() { return transformateurs; }
    public void setTransformateurs(List<Transformateur> transformateurs) { this.transformateurs = transformateurs; }
}
