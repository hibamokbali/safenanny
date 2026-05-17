package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Paiement;
import com.PI.safenanny.Repositories.PaiementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PaiementServiceImpl implements IPaiementService {
    @Autowired
    private PaiementRepository paiementRepository;
    @Override
    public Paiement creer(Paiement paiement) {
        paiement.setStatut("EN_ATTENTE");
        paiement.setMontantBloque(false);
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement bloquerMontant(Long id) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable: " + id));
        paiement.bloquerMontant();
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement libererPaiement(Long id) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable: " + id));
        paiement.libererPaiement();
        return paiementRepository.save(paiement);
    }

    @Override
    public Optional<Paiement> findByReservationId(Long reservationId) {
        return paiementRepository.findByReservationId(reservationId);
    }

    @Override
    public List<Paiement> findByStatut(String statut) {
        return paiementRepository.findByStatut(statut);
    }

    @Override
    public Optional<Paiement> findById(Long id) {
        return paiementRepository.findById(id);
    }
}
