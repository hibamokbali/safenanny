package com.PI.safenanny.Services;

import com.PI.safenanny.Entities.Avis;
import com.PI.safenanny.Repositories.AvisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service

@Transactional
public class AvisServiceImpl implements IAvisService {
    @Autowired
    private AvisRepository avisRepository;
    @Autowired
    @Lazy
    private IQualificationService qualificationService;

    @Override
    public Avis publier(Avis avis) {
        avis.publier();
        Avis avisSauvegarde = avisRepository.save(avis);

        Long babySitterId = avisSauvegarde
                .getSessionGarde()
                .getReservation()
                .getBabySitter()
                .getId();

        Long guildeId = avisSauvegarde
                .getSessionGarde()
                .getReservation()
                .getBabySitter()
                .getGuildeDeQualification()
                .getId();

        qualificationService.calculerEtSauvegarder(babySitterId, guildeId);

        return avisSauvegarde;
    }

    @Override
    public List<Avis> findByBabySitterId(Long babySitterId) {
        return avisRepository.findByBabySitterId(babySitterId);
    }

    @Override
    public BigDecimal calculerMoyenne(Long babySitterId) {
        Double moyenne = avisRepository.calculerMoyenneByBabySitterId(babySitterId);
        return moyenne != null ? BigDecimal.valueOf(moyenne) : BigDecimal.ZERO;
    }

    @Override
    public Optional<Avis> findById(Long id) {
        return avisRepository.findById(id);
    }

    @Override
    public Optional<Avis> findBySessionGardeId(Long sessionGardeId) {
        return avisRepository.findBySessionGardeId(sessionGardeId);
    }
}
