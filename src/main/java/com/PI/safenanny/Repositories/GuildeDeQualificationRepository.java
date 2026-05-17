package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.GuildeDeQualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GuildeDeQualificationRepository extends JpaRepository<GuildeDeQualification, Long> {
    Optional<GuildeDeQualification> findByNom(String nom);
}
