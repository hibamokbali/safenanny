package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "babysitters")
@DiscriminatorValue("BABYSITTER")
public class BabySitter extends Utilisateur {

    @Column(precision = 10, scale = 2)
    private BigDecimal tarifHoraire;

    @Column(length = 50)
    private String statutVerification;
    @Column
    private Double latitude;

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

    @Column
    private Double longitude;

    // ==================== CHAMPS POUR QUALIFICATION ====================
    private Integer anneeExperience;

    @ElementCollection
    @CollectionTable(name = "babysitter_langues",
            joinColumns = @JoinColumn(name = "babysitter_id"))
    @Column(name = "langue")
    private Set<String> languesParlees = new HashSet<>();

    private boolean peutGarderNourrissons = false;
    private boolean peutGarderPetiteEnfance = false;
    private boolean peutGarderScolaires = false;


    @JsonIgnore
    @OneToMany(mappedBy = "babySitter", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Qualification> qualifications = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "babySitter", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guide_qualification_id")
    private GuildeDeQualification guildeDeQualification;
    @JsonIgnore
    @OneToMany(mappedBy = "babySitter", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Document> documents = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "destinataire", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message> messagesRecus = new ArrayList<>();



    public Integer getAnneeExperience() { return anneeExperience; }
    public void setAnneeExperience(Integer anneeExperience) { this.anneeExperience = anneeExperience; }

    public Set<String> getLanguesParlees() { return languesParlees; }
    public void setLanguesParlees(Set<String> languesParlees) { this.languesParlees = languesParlees; }

    public boolean isPeutGarderNourrissons() { return peutGarderNourrissons; }
    public void setPeutGarderNourrissons(boolean peutGarderNourrissons) { this.peutGarderNourrissons = peutGarderNourrissons; }

    public boolean isPeutGarderPetiteEnfance() { return peutGarderPetiteEnfance; }
    public void setPeutGarderPetiteEnfance(boolean peutGarderPetiteEnfance) { this.peutGarderPetiteEnfance = peutGarderPetiteEnfance; }

    public boolean isPeutGarderScolaires() { return peutGarderScolaires; }
    public void setPeutGarderScolaires(boolean peutGarderScolaires) { this.peutGarderScolaires = peutGarderScolaires; }

    public List<Qualification> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<Qualification> qualifications) {
        this.qualifications = qualifications;
    }

    // Autres getters/setters existants (tarifHoraire, reservations, documents...)
    public BigDecimal getTarifHoraire() { return tarifHoraire; }
    public void setTarifHoraire(BigDecimal tarifHoraire) { this.tarifHoraire = tarifHoraire; }

    public String getStatutVerification() { return statutVerification; }
    public void setStatutVerification(String statutVerification) { this.statutVerification = statutVerification; }

    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    public GuildeDeQualification getGuildeDeQualification() { return guildeDeQualification; }
    public void setGuildeDeQualification(GuildeDeQualification guildeDeQualification) { this.guildeDeQualification = guildeDeQualification; }

    public List<Document> getDocuments() { return documents; }
    public void setDocuments(List<Document> documents) { this.documents = documents; }

    public List<Message> getMessagesRecus() { return messagesRecus; }
    public void setMessagesRecus(List<Message> messagesRecus) { this.messagesRecus = messagesRecus; }


    @Override
    public String seConnecter() {
        return "BabySitter connecté: " + getEmail();
    }

    @Override
    public void sInscrire() {
        setStatutVerification("EN_ATTENTE");
    }
    public void accepterReservation(Reservation reservation) {
        reservation.setStatut("CONFIRMEE");
    }

    public void refuserReservation(Reservation reservation) {
        reservation.setStatut("REFUSEE");
    }

    public void soumettreInformations(String profil) {
        // logique de soumission du profil
    }
}
