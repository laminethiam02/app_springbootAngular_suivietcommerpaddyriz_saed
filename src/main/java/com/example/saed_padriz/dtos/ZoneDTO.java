package com.example.saed_padriz.dtos;
import java.math.BigDecimal;

public class ZoneDTO {
    private Long id;
    private String code;
    private String nom;
    private BigDecimal superficieTotale;

    // Constructeurs
    public ZoneDTO() {}

    public ZoneDTO(Long id, String code, String nom, BigDecimal superficieTotale) {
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
}
