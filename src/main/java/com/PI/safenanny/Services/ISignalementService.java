package com.PI.safenanny.Services;

import com.PI.safenanny.Entities.Signalement;

import java.util.List;
import java.util.Optional;

public interface ISignalementService {
    Signalement soumettre(Signalement signalement);
    Signalement traiter(Long id, Long adminId);
    List<Signalement> findAll();
    List<Signalement> findByStatut(String statut);
    List<Signalement> findByParentId(Long parentId);
    Optional<Signalement> findById(Long id);
}
