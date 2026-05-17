package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Qualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QualificationRepository extends JpaRepository<Qualification, Long> {
    List<Qualification> findByBabySitterId(Long babySitterId);
    Optional<Qualification> findByBabySitterIdAndGuildeDeQualificationId(Long babySitterId, Long guildeId);
}
