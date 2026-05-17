package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.GuildeDeQualification;

import java.util.List;
import java.util.Optional;

public interface IGuildeDeQualificationService {
    GuildeDeQualification creer(GuildeDeQualification guilde);
    GuildeDeQualification modifier(Long id, GuildeDeQualification guilde);
    void supprimer(Long id);
    List<GuildeDeQualification> findAll();
    Optional<GuildeDeQualification> findById(Long id);
}
