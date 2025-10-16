package com.example.saed_padriz.dtos;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PaddyDTO {
    private Long id;
    private BigDecimal quantite;
    private BigDecimal prixAchat;
    private LocalDate dateProduction;
    private String qualite;
    private BigDecimal humidite;
    private Long producteurId;
    private String producteurNom;

    // Constructeurs
    public PaddyDTO() {}

    public PaddyDTO(Long id, BigDecimal quantite, BigDecimal prixAchat, LocalDate dateProduction,
                    String qualite, BigDecimal humidite, Long producteurId, String producteurNom) {
        this.id = id;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateProduction = dateProduction;
        this.qualite = qualite;
        this.humidite = humidite;
        this.producteurId = producteurId;
        this.producteurNom = producteurNom;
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

    public Long getProducteurId() { return producteurId; }
    public void setProducteurId(Long producteurId) { this.producteurId = producteurId; }

    public String getProducteurNom() { return producteurNom; }
    public void setProducteurNom(String producteurNom) { this.producteurNom = producteurNom; }
}
