package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "riz_blanc")
public class RizBlanc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal quantite;

    @Column(name = "prix_achat", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixAchat;

    @Column(name = "date_transformation", nullable = false)
    private LocalDate dateTransformation;

    @Column(nullable = false)
    private String qualite;

    @Column(name = "taux_brisure", nullable = false, precision = 5, scale = 2)
    private BigDecimal tauxBrisure;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transformation_id")
    private Transformation transformation;

    @OneToMany(mappedBy = "rizBlanc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Commercialisation> commercialisations = new ArrayList<>();

    // Constructeurs
    public RizBlanc() {}

    public RizBlanc(Long id, BigDecimal quantite, BigDecimal prixAchat, LocalDate dateTransformation,
                    String qualite, BigDecimal tauxBrisure, Transformation transformation) {
        this.id = id;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateTransformation = dateTransformation;
        this.qualite = qualite;
        this.tauxBrisure = tauxBrisure;
        this.transformation = transformation;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getQuantite() { return quantite; }
    public void setQuantite(BigDecimal quantite) { this.quantite = quantite; }

    public BigDecimal getPrixAchat() { return prixAchat; }
    public void setPrixAchat(BigDecimal prixAchat) { this.prixAchat = prixAchat; }

    public LocalDate getDateTransformation() { return dateTransformation; }
    public void setDateTransformation(LocalDate dateTransformation) { this.dateTransformation = dateTransformation; }

    public String getQualite() { return qualite; }
    public void setQualite(String qualite) { this.qualite = qualite; }

    public BigDecimal getTauxBrisure() { return tauxBrisure; }
    public void setTauxBrisure(BigDecimal tauxBrisure) { this.tauxBrisure = tauxBrisure; }

    public Transformation getTransformation() { return transformation; }
    public void setTransformation(Transformation transformation) { this.transformation = transformation; }

    public List<Commercialisation> getCommercialisations() { return commercialisations; }
    public void setCommercialisations(List<Commercialisation> commercialisations) { this.commercialisations = commercialisations; }
}
