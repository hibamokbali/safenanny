package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Reservation;
import com.PI.safenanny.Entities.SessionGarde;
import com.PI.safenanny.Repositories.ReservationRepository;
import com.PI.safenanny.Repositories.SessionGardeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.Optional;

@Service
@Transactional
public class SessionGardeServiceImpl implements ISessionGardeService {
    @Autowired
    private SessionGardeRepository sessionGardeRepository;
    @Autowired
    private ReservationRepository reservationRepository;
    public SessionGardeServiceImpl(
            SessionGardeRepository sessionGardeRepository,
            ReservationRepository reservationRepository) {
        this.sessionGardeRepository = sessionGardeRepository;
        this.reservationRepository = reservationRepository;
    }
    @Override
    public SessionGarde ouvrir(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + reservationId));
        SessionGarde session = new SessionGarde();
        session.setReservation(reservation);
        session.setHeureArrivee(LocalTime.now());
        session.setGpsVerifie(false);
        return sessionGardeRepository.save(session);
    }

    @Override
    public SessionGarde mettreAJour(Long id, SessionGarde sessionGarde) {
        SessionGarde existante = sessionGardeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session introuvable: " + id));
        existante.setGpsVerifie(sessionGarde.getGpsVerifie());
        existante.setJournalGarde(sessionGarde.getJournalGarde());
        return sessionGardeRepository.save(existante);
    }

    @Override
    public Boolean verifierPosition(Long id) {
        return sessionGardeRepository.findById(id)
                .map(SessionGarde::verifierPosition)
                .orElseThrow(() -> new RuntimeException("Session introuvable: " + id));
    }

    @Override
    public void declencherSOS(Long id) {
        SessionGarde session = sessionGardeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session introuvable: " + id));
        session.declencherSOS();
        // envoyer notification d'urgence
    }

    @Override
    public String genererRapport(Long id) {
        SessionGarde session = sessionGardeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session introuvable: " + id));
        session.genererRapport();
        return "Rapport de garde généré pour session #" + id;
    }

    @Override
    public Optional<SessionGarde> findById(Long id) {
        return sessionGardeRepository.findById(id);
    }

    @Override
    public Optional<SessionGarde> findByReservationId(Long reservationId) {
        return sessionGardeRepository.findByReservationId(reservationId);
    }
}
