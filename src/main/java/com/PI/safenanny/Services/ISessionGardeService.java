package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.SessionGarde;

import java.util.Optional;

public interface ISessionGardeService {
    SessionGarde ouvrir(Long reservationId);
    SessionGarde mettreAJour(Long id, SessionGarde sessionGarde);
    Boolean verifierPosition(Long id);
    void declencherSOS(Long id);
    String genererRapport(Long id);
    Optional<SessionGarde> findById(Long id);
    Optional<SessionGarde> findByReservationId(Long reservationId);
}
