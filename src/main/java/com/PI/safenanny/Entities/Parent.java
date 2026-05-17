package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parents")
@DiscriminatorValue("PARENT")

public class Parent extends Utilisateur {

    @Column
    private Double latitude;

    @Column
    private Double longitude;
    @JsonIgnore
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enfant> enfants = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "expediteur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> messagesEnvoyes = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Signalement> signalements = new ArrayList<>();

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public List<Enfant> getEnfants() {
        return enfants;
    }

    public void setEnfants(List<Enfant> enfants) {
        this.enfants = enfants;
    }

    public List<Message> getMessagesEnvoyes() {
        return messagesEnvoyes;
    }

    public void setMessagesEnvoyes(List<Message> messagesEnvoyes) {
        this.messagesEnvoyes = messagesEnvoyes;
    }

    public List<Signalement> getSignalements() {
        return signalements;
    }

    public void setSignalements(List<Signalement> signalements) {
        this.signalements = signalements;
    }

    @Override
    public String seConnecter() {
        return "Parent connecté: " + getEmail();
    }

    @Override
    public void sInscrire() {
        // logique d'inscription parent
    }

    public void faireReservation() {
        // logique de réservation
    }

    public void evaluerBabySitter(BabySitter babySitter, int note, String commentaire) {
        // logique d'évaluation
    }

    public List<BabySitter> rechercherBabySitter() {
        return new ArrayList<>();
    }

    public void soumettreSignalement(Signalement signalement) {
        signalement.setParent(this);
    }
}
