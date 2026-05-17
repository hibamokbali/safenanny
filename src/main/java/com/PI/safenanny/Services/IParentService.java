package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Parent;

import java.util.List;
import java.util.Optional;

public interface IParentService {
    Parent creer(Parent parent);
    Parent modifier(Long id, Parent parent);
    void supprimer(Long id);
    Optional<Parent> findById(Long id);
    List<Parent> findAll();
    List<BabySitter> rechercherBabySitters(String critere);
}
