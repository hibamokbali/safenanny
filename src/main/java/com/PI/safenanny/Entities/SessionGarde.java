package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "sessions_garde")

public class SessionGarde {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalTime heureArrivee;

    private Boolean gpsVerifie;

    @Column(columnDefinition = "TEXT")
    private String journalGarde;
    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;
    @JsonIgnore
    @OneToOne(mappedBy = "sessionGarde", cascade = CascadeType.ALL)
    private Avis avis;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getHeureArrivee() {
        return heureArrivee;
    }

    public void setHeureArrivee(LocalTime heureArrivee) {
        this.heureArrivee = heureArrivee;
    }

    public Boolean getGpsVerifie() {
        return gpsVerifie;
    }

    public void setGpsVerifie(Boolean gpsVerifie) {
        this.gpsVerifie = gpsVerifie;
    }

    public String getJournalGarde() {
        return journalGarde;
    }

    public void setJournalGarde(String journalGarde) {
        this.journalGarde = journalGarde;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public Avis getAvis() {
        return avis;
    }

    public void setAvis(Avis avis) {
        this.avis = avis;
    }

    public Boolean verifierPosition() {
        return gpsVerifie != null && gpsVerifie;
    }

    public void declencherSOS() {
        // logique SOS d'urgence
    }

    public void genererRapport() {
        // logique de génération du rapport de garde
    }
}
