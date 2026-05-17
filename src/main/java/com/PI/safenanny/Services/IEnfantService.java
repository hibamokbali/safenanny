package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Enfant;

import java.util.List;
import java.util.Optional;

public interface IEnfantService {
    Enfant creer(Enfant enfant);
    Enfant modifier(Long id, Enfant enfant);
    void supprimer(Long id);
    List<Enfant> findByParentId(Long parentId);
    Optional<Enfant> findById(Long id);
    String getFicheUrgence(Long id);
}
