package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Reservation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface IReservationService {
    Reservation creer(Reservation reservation);
    Reservation modifier(Long id, Reservation reservation);
    void annuler(Long id);
    Optional<Reservation> findById(Long id);
    List<Reservation> findByParentId(Long parentId);
    List<Reservation> findByBabySitterId(Long babySitterId);
    List<Reservation> findByStatut(String statut);
    Reservation confirmer(Long id);
    BigDecimal calculerCommission(Long id);
    String genererContrat(Long id);
    boolean verifierDisponibilite(Long babySitterId, LocalDate date,
                                  LocalTime heureDebut, LocalTime heureFin);
}
