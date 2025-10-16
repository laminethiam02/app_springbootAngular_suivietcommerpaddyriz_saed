package com.example.saed_padriz.dtos;
import java.math.BigDecimal;
import java.time.LocalDate;

public class RizBlancDTO {
    private Long id;
    private BigDecimal quantite;
    private BigDecimal prixAchat;
    private LocalDate dateTransformation;
    private String qualite;
    private BigDecimal tauxBrisure;
    private Long transformationId;

    // Constructeurs
    public RizBlancDTO() {}

    public RizBlancDTO(Long id, BigDecimal quantite, BigDecimal prixAchat, LocalDate dateTransformation,
                       String qualite, BigDecimal tauxBrisure, Long transformationId) {
        this.id = id;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateTransformation = dateTransformation;
        this.qualite = qualite;
        this.tauxBrisure = tauxBrisure;
        this.transformationId = transformationId;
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

    public Long getTransformationId() { return transformationId; }
    public void setTransformationId(Long transformationId) { this.transformationId = transformationId; }
}
