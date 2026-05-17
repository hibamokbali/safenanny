package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Paiement;

import java.util.List;
import java.util.Optional;

public interface IPaiementService {
    Paiement creer(Paiement paiement);
    Paiement bloquerMontant(Long id);
    Paiement libererPaiement(Long id);
    Optional<Paiement> findByReservationId(Long reservationId);
    List<Paiement> findByStatut(String statut);
    Optional<Paiement> findById(Long id);
}
