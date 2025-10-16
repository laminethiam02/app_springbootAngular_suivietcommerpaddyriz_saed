package com.example.saed_padriz.dtos;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TransformationDTO {
    private Long id;
    private LocalDate dateTransformation;
    private BigDecimal quantitePaddyUtilise;
    private BigDecimal quantiteRizBlancObtenu;
    private BigDecimal coefficientTransformation;
    private BigDecimal rendement;
    private String observations;
    private Long transformateurId;
    private String transformateurNom;
    private Long paddyId;
    private Long rizBlancId;

    // Constructeurs
    public TransformationDTO() {}

    public TransformationDTO(Long id, LocalDate dateTransformation, BigDecimal quantitePaddyUtilise,
                             BigDecimal quantiteRizBlancObtenu, BigDecimal coefficientTransformation,
                             BigDecimal rendement, String observations, Long transformateurId,
                             String transformateurNom, Long paddyId, Long rizBlancId) {
        this.id = id;
        this.dateTransformation = dateTransformation;
        this.quantitePaddyUtilise = quantitePaddyUtilise;
        this.quantiteRizBlancObtenu = quantiteRizBlancObtenu;
        this.coefficientTransformation = coefficientTransformation;
        this.rendement = rendement;
        this.observations = observations;
        this.transformateurId = transformateurId;
        this.transformateurNom = transformateurNom;
        this.paddyId = paddyId;
        this.rizBlancId = rizBlancId;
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

    public Long getTransformateurId() { return transformateurId; }
    public void setTransformateurId(Long transformateurId) { this.transformateurId = transformateurId; }

    public String getTransformateurNom() { return transformateurNom; }
    public void setTransformateurNom(String transformateurNom) { this.transformateurNom = transformateurNom; }

    public Long getPaddyId() { return paddyId; }
    public void setPaddyId(Long paddyId) { this.paddyId = paddyId; }

    public Long getRizBlancId() { return rizBlancId; }
    public void setRizBlancId(Long rizBlancId) { this.rizBlancId = rizBlancId; }
}
