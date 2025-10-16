package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "commercialisations")
public class Commercialisation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_vente", nullable = false)
    private LocalDate dateVente;

    @Column(name = "quantite_vendue", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantiteVendue;

    @Column(name = "prix_vente", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixVente;

    @Column(name = "mode_paiement", nullable = false)
    private String modePaiement;

    @Column(nullable = false)
    private String statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paddy_id")
    private Paddy paddy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "riz_blanc_id")
    private RizBlanc rizBlanc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "acheteur_id")
    private Acheteur acheteur;

    // Constructeurs
    public Commercialisation() {}

    public Commercialisation(Long id, LocalDate dateVente, BigDecimal quantiteVendue, BigDecimal prixVente,
                             String modePaiement, String statut, Paddy paddy, RizBlanc rizBlanc, Acheteur acheteur) {
        this.id = id;
        this.dateVente = dateVente;
        this.quantiteVendue = quantiteVendue;
        this.prixVente = prixVente;
        this.modePaiement = modePaiement;
        this.statut = statut;
        this.paddy = paddy;
        this.rizBlanc = rizBlanc;
        this.acheteur = acheteur;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateVente() { return dateVente; }
    public void setDateVente(LocalDate dateVente) { this.dateVente = dateVente; }

    public BigDecimal getQuantiteVendue() { return quantiteVendue; }
    public void setQuantiteVendue(BigDecimal quantiteVendue) { this.quantiteVendue = quantiteVendue; }

    public BigDecimal getPrixVente() { return prixVente; }
    public void setPrixVente(BigDecimal prixVente) { this.prixVente = prixVente; }

    public String getModePaiement() { return modePaiement; }
    public void setModePaiement(String modePaiement) { this.modePaiement = modePaiement; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Paddy getPaddy() { return paddy; }
    public void setPaddy(Paddy paddy) { this.paddy = paddy; }

    public RizBlanc getRizBlanc() { return rizBlanc; }
    public void setRizBlanc(RizBlanc rizBlanc) { this.rizBlanc = rizBlanc; }

    public Acheteur getAcheteur() { return acheteur; }
    public void setAcheteur(Acheteur acheteur) { this.acheteur = acheteur; }
}
