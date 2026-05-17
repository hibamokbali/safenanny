package com.PI.safenanny.Services;

import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Document;
import com.PI.safenanny.Entities.DocumentType;
import com.PI.safenanny.Entities.GuildeDeQualification;
import com.PI.safenanny.Entities.Qualification;
import com.PI.safenanny.Repositories.AvisRepository;
import com.PI.safenanny.Repositories.BabySitterRepository;
import com.PI.safenanny.Repositories.DocumentRepository;
import com.PI.safenanny.Repositories.GuildeDeQualificationRepository;
import com.PI.safenanny.Repositories.QualificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class QualificationServiceImpl implements IQualificationService {

    @Autowired
    private QualificationRepository qualificationRepository;
    @Autowired
    private BabySitterRepository babySitterRepository;
    @Autowired
    private GuildeDeQualificationRepository guildeRepository;
    @Autowired
    private AvisRepository avisRepository;
    @Autowired
    private DocumentRepository documentRepository;

    @Override
    public Qualification calculerEtSauvegarder(Long babySitterId, Long guildeId) {

        BabySitter babySitter = babySitterRepository.findById(babySitterId)
                .orElseThrow(() -> new RuntimeException("BabySitter introuvable: " + babySitterId));

        GuildeDeQualification guilde = guildeRepository.findById(guildeId)
                .orElseThrow(() -> new RuntimeException("Guilde introuvable: " + guildeId));

        List<Document> documentsValides = documentRepository
                .findByBabySitterIdAndStatut(babySitterId, "VALIDE");

        // ===== SCORE GRILLE max 19 pts =====
        int scoreGrille = 0;
        scoreGrille += calculerExperience(babySitter);
        scoreGrille += calculerDiplome(documentsValides);
        scoreGrille += calculerFormationMedicale(documentsValides);
        scoreGrille += calculerSecourisme(documentsValides);
        scoreGrille += calculerLangues(babySitter);
        scoreGrille += calculerTranchesAge(babySitter);
        scoreGrille = Math.min(scoreGrille, 19);

        // ===== BONUS AVIS PARENTS =====
        Double moyenneAvis = avisRepository
                .calculerMoyenneByBabySitterId(babySitterId);
        int bonusAvis = calculerBonusAvis(moyenneAvis);

        // ===== SCORE TOTAL =====
        int scoreTotal = scoreGrille + bonusAvis;

        // ===== NIVEAU ET BADGE =====
        boolean documentsValidesBool = !documentsValides.isEmpty();
        String niveau = determinerNiveau(scoreTotal, documentsValidesBool);
        String badge  = determinerBadge(scoreTotal, documentsValidesBool);

        // ===== SAUVEGARDE =====
        Qualification qualification = qualificationRepository
                .findByBabySitterIdAndGuildeDeQualificationId(babySitterId, guildeId)
                .orElse(new Qualification());

        qualification.setBabySitter(babySitter);
        qualification.setGuildeDeQualification(guilde);
        qualification.setScoreTotal(scoreTotal);
        qualification.setNiveau(niveau);
        qualification.setBadge(badge);
        qualification.setDateObtention(LocalDate.now());

        if (documentsValidesBool) {
            qualification.activerVisibiliteProfile();
        } else {
            qualification.bloquerVisibiliteProfile();
        }

        return qualificationRepository.save(qualification);
    }

    // Exp : <1an=1 | 1-3ans=2 | >3ans=3
    private int calculerExperience(BabySitter bs) {
        if (bs.getAnneeExperience() == null) return 0;
        if (bs.getAnneeExperience() < 1)     return 1;
        if (bs.getAnneeExperience() <= 3)    return 2;
        return 3;
    }

    // Diplome : Aucun=0 | Bac=1 | BacSTSS=2 | Superieur=3
    private int calculerDiplome(List<Document> docs) {
        if (hasDocumentType(docs, DocumentType.LICENCE,
                DocumentType.MASTER,
                DocumentType.SUPERIEUR))    return 3;
        if (hasDocumentType(docs, DocumentType.BAC_STSS)) return 2;
        if (hasDocumentType(docs, DocumentType.BAC))      return 1;
        return 0;
    }

    // Formation medicale : AideSoignante=3 | Infirmiere/Auxiliaire=4
    private int calculerFormationMedicale(List<Document> docs) {
        if (hasDocumentType(docs, DocumentType.INFIRMIERE,
                DocumentType.AUXILIAIRE_PUERICULTURE)) return 4;
        if (hasDocumentType(docs, DocumentType.AIDE_SOIGNANTE))     return 3;
        return 0;
    }

    // Secourisme : PSC1/BAFA/PremiersSecours=2
    private int calculerSecourisme(List<Document> docs) {
        return hasDocumentType(docs,
                DocumentType.PSC1,
                DocumentType.BAFA,
                DocumentType.PREMIERS_SECOURS,
                DocumentType.SECOURISME) ? 2 : 0;
    }

    // Langues : 1pt/langue max 3
    private int calculerLangues(BabySitter bs) {
        if (bs.getLanguesParlees() == null) return 0;
        return Math.min(bs.getLanguesParlees().size(), 3);
    }

    // Tranches age : Nourrissons=2 | PetiteEnfance=1 | Scolaires=1
    private int calculerTranchesAge(BabySitter bs) {
        int score = 0;
        if (bs.isPeutGarderNourrissons())   score += 2;
        if (bs.isPeutGarderPetiteEnfance()) score += 1;
        if (bs.isPeutGarderScolaires())     score += 1;
        return score;
    }

    // Bonus avis : moyenne/5 → bonus pts
    private int calculerBonusAvis(Double moyenne) {
        if (moyenne == null)   return 0;
        if (moyenne >= 4.5)    return 3;
        if (moyenne >= 3.5)    return 2;
        if (moyenne >= 2.5)    return 1;
        return 0;
    }

    // Niveau : 0-5=Debutante | 6-10=Confirmee | 11-15=Experte | 16+=ExperteCertifiee
    // Alt 3a : documents non valides → Debutante forcé
    private String determinerNiveau(int scoreTotal, boolean documentsValides) {
        if (!documentsValides) return "DEBUTANTE";
        if (scoreTotal >= 16)  return "EXPERTE_CERTIFIEE";
        if (scoreTotal >= 11)  return "EXPERTE";
        if (scoreTotal >= 6)   return "CONFIRMEE";
        return "DEBUTANTE";
    }

    // Badge : Bronze | Argent | Or | Platine
    private String determinerBadge(int scoreTotal, boolean documentsValides) {
        if (!documentsValides) return "Bronze";
        if (scoreTotal >= 16)  return "Platine";
        if (scoreTotal >= 11)  return "Or";
        if (scoreTotal >= 6)   return "Argent";
        return "Bronze";
    }

    private boolean hasDocumentType(List<Document> docs, DocumentType... types) {
        if (docs == null) return false;
        for (Document doc : docs)
            for (DocumentType type : types)
                if (doc.getTypeDocument() == type) return true;
        return false;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Qualification> findByBabySitterId(Long babySitterId) {
        return qualificationRepository.findByBabySitterId(babySitterId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Qualification> findById(Long id) {
        return qualificationRepository.findById(id);
    }

    @Override
    public void toggleVisibilite(Long id, boolean visible) {
        Qualification q = qualificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Qualification introuvable: " + id));
        q.setVisibiliteProfile(visible);
        qualificationRepository.save(q);
    }
}
