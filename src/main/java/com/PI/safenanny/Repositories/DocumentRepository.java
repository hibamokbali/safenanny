package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Document;
import com.PI.safenanny.Entities.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByBabySitterId(Long babySitterId);
    List<Document> findByStatut(String statut);
    List<Document> findByBabySitterIdAndTypeDocument(Long babySitterId, DocumentType typeDocument);
    boolean existsByBabySitterIdAndTypeDocument(Long babySitterId, DocumentType typeDocument);
    List<Document> findByBabySitterIdAndStatut(Long babySitterId, String statut);
}