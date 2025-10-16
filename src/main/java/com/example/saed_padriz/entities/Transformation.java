package com.example.saed_padriz.entities;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transformations")
public class Transformation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_transformation", nullable = false)
    private LocalDate dateTransformation;

    @Column(name = "quantite_paddy_utilise", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantitePaddyUtilise;

    @Column(name = "quantite_riz_blanc_obtenu", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantiteRizBlancObtenu;

    @Column(name = "coefficient_transformation", nullable = false, precision = 5, scale = 3)
    private BigDecimal coefficientTransformation;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal rendement;

    @Column(columnDefinition = "TEXT")
    private String observations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transformateur_id")
    private Transformateur transformateur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paddy_id")
    private Paddy paddy;

    @OneToOne(mappedBy = "transformation", cascade = CascadeType.ALL)
    private RizBlanc rizBlanc;

    // Constructeurs
    public Transformation() {}

    public Transformation(Long id, LocalDate dateTransformation, BigDecimal quantitePaddyUtilise,
                          BigDecimal quantiteRizBlancObtenu, BigDecimal coefficientTransformation,
                          BigDecimal rendement, String observations, Transformateur transformateur, Paddy paddy) {
        this.id = id;
        this.dateTransformation = dateTransformation;
        this.quantitePaddyUtilise = quantitePaddyUtilise;
        this.quantiteRizBlancObtenu = quantiteRizBlancObtenu;
        this.coefficientTransformation = coefficientTransformation;
        this.rendement = rendement;
        this.observations = observations;
        this.transformateur = transformateur;
        this.paddy = paddy;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateTransformation() { return dateTransformation; }
    public void setDateTransformation(LocalDate dateTransformation) { this.dateTransformation = dateTransformation; }

    public BigDecimal getQuantitePaddyUtilise() { return quantitePaddyUtilise; }
    public void setQuantitePaddyUtilise(BigDecimal quantitePaddyUtilise) { this.quantitePaddyUtilise = quantitePaddyUtilise; }

    public BigDecimal getQuantiteRizBlancObtenu() { return quantiteRizBlancObtenu; }
    public void setQuantiteRizBlancObtenu(BigDecimal quantiteRizBlancObtenu) { this.quantiteRizBlancObtenu = quantiteRizBlancObtenu; }

    public BigDecimal getCoefficientTransformation() { return coefficientTransformation; }
    public void setCoefficientTransformation(BigDecimal coefficientTransformation) { this.coefficientTransformation = coefficientTransformation; }

    public BigDecimal getRendement() { return rendement; }
    public void setRendement(BigDecimal rendement) { this.rendement = rendement; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public Transformateur getTransformateur() { return transformateur; }
    public void setTransformateur(Transformateur transformateur) { this.transformateur = transformateur; }

    public Paddy getPaddy() { return paddy; }
    public void setPaddy(Paddy paddy) { this.paddy = paddy; }

    public RizBlanc getRizBlanc() { return rizBlanc; }
    public void setRizBlanc(RizBlanc rizBlanc) { this.rizBlanc = rizBlanc; }
}
