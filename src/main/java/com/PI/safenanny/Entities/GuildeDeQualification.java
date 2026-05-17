package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "guildes_qualification")
public class GuildeDeQualification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;
    @JsonIgnore
    @OneToMany(mappedBy = "guildeDeQualification", fetch = FetchType.LAZY)
    private List<BabySitter> babySitters = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "guildeDeQualification", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Qualification> qualifications = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<BabySitter> getBabySitters() {
        return babySitters;
    }

    public void setBabySitters(List<BabySitter> babySitters) {
        this.babySitters = babySitters;
    }

    public List<Qualification> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<Qualification> qualifications) {
        this.qualifications = qualifications;
    }

    public List<String> obtenirCriteres() {
        return new ArrayList<>();
    }

    public Integer calculerScoreGrille(String profil, List<String> listeCriteres) {
        return 0;
    }
}
