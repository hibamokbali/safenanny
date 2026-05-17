package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Avis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AvisRepository extends JpaRepository<Avis, Long> {
    Optional<Avis> findBySessionGardeId(Long sessionGardeId);

    @Query("SELECT a FROM Avis a JOIN a.sessionGarde s JOIN s.reservation r WHERE r.babySitter.id = :babySitterId")
    List<Avis> findByBabySitterId(@Param("babySitterId") Long babySitterId);

    @Query("SELECT AVG(a.note) FROM Avis a JOIN a.sessionGarde s JOIN s.reservation r WHERE r.babySitter.id = :babySitterId")
    Double calculerMoyenneByBabySitterId(@Param("babySitterId") Long babySitterId);
}
