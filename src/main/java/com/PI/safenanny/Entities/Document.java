package com.PI.safenanny.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)           // ← IMPORTANT
    @Column(length = 100, nullable = false)
    private DocumentType typeDocument;     // Changé de String → Enum

    @Column(length = 50)
    private String statut; // EN_ATTENTE, VALIDE, REJETE


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "babysitter_id", nullable = false)
    private BabySitter babySitter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;


    public void valider() {
        this.statut = "VALIDE";
    }

    public void rejeter() {
        this.statut = "REJETE";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public DocumentType getTypeDocument() { return typeDocument; }
    public void setTypeDocument(DocumentType typeDocument) { this.typeDocument = typeDocument; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public BabySitter getBabySitter() { return babySitter; }
    public void setBabySitter(BabySitter babySitter) { this.babySitter = babySitter; }

    public Admin getAdmin() { return admin; }
    public void setAdmin(Admin admin) { this.admin = admin; }

}
