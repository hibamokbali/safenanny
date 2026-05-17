package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "avis")
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer note; // 1 à 5

    @Column(columnDefinition = "TEXT")
    private String commentaire;

    private LocalDate dateAvis;
    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_garde_id", nullable = false)
    private SessionGarde sessionGarde;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNote() {
        return note;
    }

    public void setNote(Integer note) {
        this.note = note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDate getDateAvis() {
        return dateAvis;
    }

    public void setDateAvis(LocalDate dateAvis) {
        this.dateAvis = dateAvis;
    }

    public SessionGarde getSessionGarde() {
        return sessionGarde;
    }

    public void setSessionGarde(SessionGarde sessionGarde) {
        this.sessionGarde = sessionGarde;
    }

    public void publier() {
        this.dateAvis = LocalDate.now();
    }

    public static BigDecimal calculerMoyenneAvis(List<Avis> listeAvis) {
        if (listeAvis == null || listeAvis.isEmpty()) return BigDecimal.ZERO;
        double moyenne = listeAvis.stream()
                .mapToInt(Avis::getNote)
                .average()
                .orElse(0.0);
        return BigDecimal.valueOf(moyenne);
    }
}
