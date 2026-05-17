package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservations")

public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dateReservation;

    @Column(nullable = false)
    private LocalTime heureDebut;

    @Column(nullable = false)
    private LocalTime heureFin;

    @Column(length = 50)
    private String statut; // EN_ATTENTE, CONFIRMEE, REFUSEE, TERMINEE, ANNULEE

    @Column(precision = 10, scale = 2)
    private BigDecimal montantTotal;

    @Column(precision = 10, scale = 2)
    private BigDecimal commission;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", nullable = true) //
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler",
            "reservations", "enfants", "messagesEnvoyes", "signalements"})
    private Parent parent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "babysitter_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler",
            "reservations", "documents", "qualifications", "messagesRecus"})
    private BabySitter babySitter;
    @JsonIgnore
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    @JsonIgnoreProperties({"reservation"})
    private SessionGarde sessionGarde;
    @JsonIgnore
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    @JsonIgnoreProperties({"reservation"})
    private Paiement paiement;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public BigDecimal getCommission() {
        return commission;
    }

    public void setCommission(BigDecimal commission) {
        this.commission = commission;
    }

    public Parent getParent() {
        return parent;
    }

    public void setParent(Parent parent) {
        this.parent = parent;
    }

    public BabySitter getBabySitter() {
        return babySitter;
    }

    public void setBabySitter(BabySitter babySitter) {
        this.babySitter = babySitter;
    }

    public SessionGarde getSessionGarde() {
        return sessionGarde;
    }

    public void setSessionGarde(SessionGarde sessionGarde) {
        this.sessionGarde = sessionGarde;
    }

    public Paiement getPaiement() {
        return paiement;
    }

    public void setPaiement(Paiement paiement) {
        this.paiement = paiement;
    }

    public void confirmer() {
        this.statut = "CONFIRMEE";
    }

    public void genererContrat() {
        // logique de génération du contrat
    }

    public BigDecimal calculerCommission() {
        if (montantTotal != null) {
            this.commission = montantTotal.multiply(BigDecimal.valueOf(0.10));
        }
        return this.commission;
    }
}
