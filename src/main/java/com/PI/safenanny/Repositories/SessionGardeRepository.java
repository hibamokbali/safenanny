package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.SessionGarde;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SessionGardeRepository extends JpaRepository<SessionGarde, Long> {
    Optional<SessionGarde> findByReservationId(Long reservationId);
}
