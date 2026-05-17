package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "qualifications")

public class Qualification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String niveau;

    private Integer scoreTotal;

    @Column(length = 100)
    private String badge;

    private LocalDate dateObtention;

    @Column(length = 200)
    private String certificat;

    private Boolean visibiliteProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "babysitter_id", nullable = false)
    private BabySitter babySitter;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guilde_qualification_id", nullable = false)
    private GuildeDeQualification guildeDeQualification;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public Integer getScoreTotal() { return scoreTotal; }
    public void setScoreTotal(Integer scoreTotal) { this.scoreTotal = scoreTotal; }

    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }

    public LocalDate getDateObtention() { return dateObtention; }
    public void setDateObtention(LocalDate dateObtention) { this.dateObtention = dateObtention; }

    public String getCertificat() { return certificat; }
    public void setCertificat(String certificat) { this.certificat = certificat; }

    public Boolean getVisibiliteProfile() { return visibiliteProfile; }
    public void setVisibiliteProfile(Boolean visibiliteProfile) {
        this.visibiliteProfile = visibiliteProfile;
    }

    public BabySitter getBabySitter() { return babySitter; }
    public void setBabySitter(BabySitter babySitter) { this.babySitter = babySitter; }

    public GuildeDeQualification getGuildeDeQualification() { return guildeDeQualification; }
    public void setGuildeDeQualification(GuildeDeQualification guildeDeQualification) {
        this.guildeDeQualification = guildeDeQualification;
    }

    public void bloquerVisibiliteProfile() {
        this.visibiliteProfile = false;
    }

    public void activerVisibiliteProfile() {
        this.visibiliteProfile = true;
    }

    public void sauvegarderQualification(Integer score, String niveau, String badge) {
        this.scoreTotal = score;
        this.niveau = niveau;
        this.badge = badge;
        this.dateObtention = LocalDate.now();
    }

}
