package com.example.saed_padriz.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "udas")
@PrimaryKeyJoinColumn(name = "transformateur_id")
public class UDA extends Transformateur {
    @Column(name = "numero_enregistrement", nullable = false, unique = true)
    private String numeroEnregistrement;

    @Column(name = "nom_president", nullable = false)
    private String nomPresident;

    @Column(name = "nombre_membres", nullable = false)
    private Integer nombreMembres;

    // Constructeurs
    public UDA() {}

    public UDA(Long id, String nom, String localisation, Zone zone, String numeroEnregistrement, String nomPresident, Integer nombreMembres) {
        super(id, nom, localisation, zone);
        this.numeroEnregistrement = numeroEnregistrement;
        this.nomPresident = nomPresident;
        this.nombreMembres = nombreMembres;
    }

    // Getters et Setters
    public String getNumeroEnregistrement() { return numeroEnregistrement; }
    public void setNumeroEnregistrement(String numeroEnregistrement) { this.numeroEnregistrement = numeroEnregistrement; }

    public String getNomPresident() { return nomPresident; }
    public void setNomPresident(String nomPresident) { this.nomPresident = nomPresident; }

    public Integer getNombreMembres() { return nombreMembres; }
    public void setNombreMembres(Integer nombreMembres) { this.nombreMembres = nombreMembres; }
}
