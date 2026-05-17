package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Signalement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SignalementRepository extends JpaRepository<Signalement, Long> {
    List<Signalement> findByStatut(String statut);
    List<Signalement> findByParentId(Long parentId);
    List<Signalement> findByAdminId(Long adminId);
}
