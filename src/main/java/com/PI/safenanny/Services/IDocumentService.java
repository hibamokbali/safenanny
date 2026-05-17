package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Document;

import java.util.List;
import java.util.Optional;

public interface IDocumentService {
    Document soumettre(Document document);
    Document valider(Long id, Long adminId);
    Document rejeter(Long id, Long adminId);
    List<Document> findByBabySitterId(Long babySitterId);
    List<Document> findByStatut(String statut);
    Optional<Document> findById(Long id);
}
