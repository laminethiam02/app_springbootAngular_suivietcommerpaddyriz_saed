package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "paddies")
public class Paddy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal quantite;

    @Column(name = "prix_achat", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixAchat;

    @Column(name = "date_production", nullable = false)
    private LocalDate dateProduction;

    @Column(nullable = false)
    private String qualite;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal humidite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producteur_id")
    private Producteur producteur;

    @OneToMany(mappedBy = "paddy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transformation> transformations = new ArrayList<>();

    @OneToMany(mappedBy = "paddy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Commercialisation> commercialisations = new ArrayList<>();

    // Constructeurs
    public Paddy() {}

    public Paddy(Long id, BigDecimal quantite, BigDecimal prixAchat, LocalDate dateProduction, String qualite, BigDecimal humidite, Producteur producteur) {
        this.id = id;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateProduction = dateProduction;
        this.qualite = qualite;
        this.humidite = humidite;
        this.producteur = producteur;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getQuantite() { return quantite; }
    public void setQuantite(BigDecimal quantite) { this.quantite = quantite; }

    public BigDecimal getPrixAchat() { return prixAchat; }
    public void setPrixAchat(BigDecimal prixAchat) { this.prixAchat = prixAchat; }

    public LocalDate getDateProduction() { return dateProduction; }
    public void setDateProduction(LocalDate dateProduction) { this.dateProduction = dateProduction; }

    public String getQualite() { return qualite; }
    public void setQualite(String qualite) { this.qualite = qualite; }

    public BigDecimal getHumidite() { return humidite; }
    public void setHumidite(BigDecimal humidite) { this.humidite = humidite; }

    public Producteur getProducteur() { return producteur; }
    public void setProducteur(Producteur producteur) { this.producteur = producteur; }

    public List<Transformation> getTransformations() { return transformations; }
    public void setTransformations(List<Transformation> transformations) { this.transformations = transformations; }

    public List<Commercialisation> getCommercialisations() { return commercialisations; }
    public void setCommercialisations(List<Commercialisation> commercialisations) { this.commercialisations = commercialisations; }
}
