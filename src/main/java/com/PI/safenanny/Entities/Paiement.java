package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "paiements")

public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal montant;

    @Column(precision = 10, scale = 2)
    private BigDecimal commission;

    @Column(length = 50)
    private String methodePaiement; // CARTE, VIREMENT, ESPECES

    @Column(length = 50)
    private String statut; // EN_ATTENTE, BLOQUE, LIBERE, REMBOURSE

    private Boolean montantBloque;
    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public BigDecimal getCommission() {
        return commission;
    }

    public void setCommission(BigDecimal commission) {
        this.commission = commission;
    }

    public String getMethodePaiement() {
        return methodePaiement;
    }

    public void setMethodePaiement(String methodePaiement) {
        this.methodePaiement = methodePaiement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getMontantBloque() {
        return montantBloque;
    }

    public void setMontantBloque(Boolean montantBloque) {
        this.montantBloque = montantBloque;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public void bloquerMontant() {
        this.montantBloque = true;
        this.statut = "BLOQUE";
    }

    public void libererPaiement() {
        this.montantBloque = false;
        this.statut = "LIBERE";
    }
}
