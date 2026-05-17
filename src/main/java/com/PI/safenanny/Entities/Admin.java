package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "admins")
@DiscriminatorValue("ADMIN")

public class Admin extends Utilisateur {
@JsonIgnore
    @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Document> documentsVerifies = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Signalement> signalementsTraites = new ArrayList<>();

    @Override
    public String seConnecter() {
        return "Admin connecté: " + getEmail();
    }

    public List<Document> getDocumentsVerifies() {
        return documentsVerifies;
    }

    public List<Signalement> getSignalementsTraites() {
        return signalementsTraites;
    }

    @Override
    public void sInscrire() {
        // Admin créé manuellement
    }

    public void validerDocument(Document document) {
        document.setStatut("VALIDE");
    }

    public void rejeterDocument(Document document) {
        document.setStatut("REJETE");
    }

    public void activerCompte(Utilisateur utilisateur) {
        // logique d'activation
    }

    public void desactiverCompte(Utilisateur utilisateur) {
        // logique de désactivation
    }

    public List<Object> consulterStatistiques() {
        return new ArrayList<>();
    }

    public List<Signalement> consulterSignalements() {
        return new ArrayList<>();
    }

    public List<BabySitter> rechercherParCritere(String critere) {
        return new ArrayList<>();
    }
}
