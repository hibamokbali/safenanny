package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Admin;
import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Document;
import com.PI.safenanny.Repositories.AdminRepository;
import com.PI.safenanny.Repositories.BabySitterRepository;
import com.PI.safenanny.Repositories.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DocumentServiceImpl implements IDocumentService {
@Autowired
    private DocumentRepository documentRepository;
 @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private BabySitterRepository babySitterRepository;
    @Override
    public Document soumettre(Document document) {

        if (document.getBabySitter() != null &&
                document.getBabySitter().getId() != null) {
            BabySitter babySitter = babySitterRepository
                    .findById(document.getBabySitter().getId())
                    .orElseThrow(() -> new RuntimeException("BabySitter introuvable"));
            document.setBabySitter(babySitter);
        }

        boolean dejaExiste = documentRepository
                .existsByBabySitterIdAndTypeDocument(
                        document.getBabySitter().getId(),
                        document.getTypeDocument() // déjà un DocumentType
                );

        if (dejaExiste) {
            throw new RuntimeException("Vous avez déjà soumis un document de type : "
                    + document.getTypeDocument());
        }

        document.setStatut("EN_ATTENTE");
        return documentRepository.save(document);
    }


    @Override
    public Document valider(Long id, Long adminId) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document introuvable: " + id));
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin introuvable: " + adminId));
        document.setAdmin(admin);
        document.valider();
        return documentRepository.save(document);
    }

    @Override
    public Document rejeter(Long id, Long adminId) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document introuvable: " + id));
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin introuvable: " + adminId));
        document.setAdmin(admin);
        document.rejeter();
        return documentRepository.save(document);
    }

    @Override
    public List<Document> findByBabySitterId(Long babySitterId) {
        return documentRepository.findByBabySitterId(babySitterId);
    }

    @Override
    public List<Document> findByStatut(String statut) {
        return documentRepository.findByStatut(statut);
    }

    @Override
    public Optional<Document> findById(Long id) {
        return documentRepository.findById(id);
    }
}
