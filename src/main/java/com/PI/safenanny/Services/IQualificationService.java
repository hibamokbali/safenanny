package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Qualification;

import java.util.List;
import java.util.Optional;

public interface IQualificationService {
    Qualification calculerEtSauvegarder(Long babySitterId, Long guildeId);
    List<Qualification> findByBabySitterId(Long babySitterId);
    Optional<Qualification> findById(Long id);
    void toggleVisibilite(Long id, boolean visible);
}

