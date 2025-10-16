package com.example.saed_padriz.dtos;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CommercialisationDTO {
    private Long id;
    private LocalDate dateVente;
    private BigDecimal quantiteVendue;
    private BigDecimal prixVente;
    private String modePaiement;
    private String statut;
    private Long paddyId;
    private Long rizBlancId;
    private Long acheteurId;
    private String acheteurNom;

    // Constructeurs
    public CommercialisationDTO() {}

    public CommercialisationDTO(Long id, LocalDate dateVente, BigDecimal quantiteVendue, BigDecimal prixVente,
                                String modePaiement, String statut, Long paddyId, Long rizBlancId,
                                Long acheteurId, String acheteurNom) {
        this.id = id;
        this.dateVente = dateVente;
        this.quantiteVendue = quantiteVendue;
        this.prixVente = prixVente;
        this.modePaiement = modePaiement;
        this.statut = statut;
        this.paddyId = paddyId;
        this.rizBlancId = rizBlancId;
        this.acheteurId = acheteurId;
        this.acheteurNom = acheteurNom;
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

    public Long getPaddyId() { return paddyId; }
    public void setPaddyId(Long paddyId) { this.paddyId = paddyId; }

    public Long getRizBlancId() { return rizBlancId; }
    public void setRizBlancId(Long rizBlancId) { this.rizBlancId = rizBlancId; }

    public Long getAcheteurId() { return acheteurId; }
    public void setAcheteurId(Long acheteurId) { this.acheteurId = acheteurId; }

    public String getAcheteurNom() { return acheteurNom; }
    public void setAcheteurNom(String acheteurNom) { this.acheteurNom = acheteurNom; }
}
