package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Paiement;
import com.PI.safenanny.Entities.Reservation;
import com.PI.safenanny.Repositories.BabySitterRepository;
import com.PI.safenanny.Repositories.PaiementRepository;
import com.PI.safenanny.Repositories.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service

@Transactional
public class ReservationServiceImpl implements IReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private BabySitterRepository babySitterRepository;

    @Autowired
    private PaiementRepository paiementRepository;

    @Override
    public Reservation creer(Reservation reservation) {
        // Charger la vraie BabySitter depuis la base
        BabySitter babySitter = babySitterRepository
                .findById(reservation.getBabySitter().getId())
                .orElseThrow(() -> new RuntimeException("BabySitter introuvable"));

        if (!"VALIDE".equals(babySitter.getStatutVerification())) {
            throw new RuntimeException("Baby-sitter non validée");
        }

        if (reservationRepository.existsConflitHoraire(
                babySitter.getId(),
                reservation.getDateReservation(),
                reservation.getHeureDebut(),
                reservation.getHeureFin())) {
            throw new RuntimeException("Créneau indisponible");
        }

        reservation.setBabySitter(babySitter); //
        reservation.setStatut("EN_ATTENTE");
        reservation.calculerCommission();
        Reservation saved = reservationRepository.save(reservation);

        Paiement paiement = new Paiement();
        paiement.setReservation(saved);
        paiement.setMontant(saved.getMontantTotal());
        paiement.bloquerMontant();
        paiementRepository.save(paiement);

        return saved;
    }

    @Override
    public Reservation modifier(Long id, Reservation reservation) {
        Reservation existante = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + id));
        existante.setDateReservation(reservation.getDateReservation());
        existante.setHeureDebut(reservation.getHeureDebut());
        existante.setHeureFin(reservation.getHeureFin());
        existante.setMontantTotal(reservation.getMontantTotal());
        return reservationRepository.save(existante);
    }


    @Override
    public void annuler(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + id));
        r.setStatut("ANNULEE");

        // UC-02 10a — Libérer paiement
        paiementRepository.findByReservationId(id).ifPresent(p -> {
            p.libererPaiement();
            paiementRepository.save(p);
        });

        reservationRepository.save(r);
    }


    @Override
    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }


    @Override
    public List<Reservation> findByParentId(Long parentId) {
        return reservationRepository.findByParentId(parentId);
    }


    @Override
    public List<Reservation> findByBabySitterId(Long babySitterId) {
        return reservationRepository.findByBabySitterId(babySitterId);
    }


    @Override
    public List<Reservation> findByStatut(String statut) {
        return reservationRepository.findByStatut(statut);
    }

    @Override
    public Reservation confirmer(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + id));
        r.confirmer();

        // UC-02 11 — bloquer paiement après confirmation
        paiementRepository.findByReservationId(id).ifPresent(p -> {
            p.bloquerMontant();
            paiementRepository.save(p);
        });

        return reservationRepository.save(r);
    }

    @Override
    public BigDecimal calculerCommission(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + id))
                .calculerCommission();
    }

    @Override
    public String genererContrat(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + id));
        return String.format(
                "Contrat #%d | %s | %s → %s | %s DT | %s",
                r.getId(),
                r.getDateReservation(),
                r.getHeureDebut(),
                r.getHeureFin(),
                r.getMontantTotal(),
                r.getStatut());
    }

    @Override
    public boolean verifierDisponibilite(Long babySitterId, LocalDate date, LocalTime heureDebut, LocalTime heureFin) {
        return !reservationRepository.existsConflitHoraire(
                babySitterId, date, heureDebut, heureFin);
    }
}
