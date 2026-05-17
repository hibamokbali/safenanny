package com.PI.safenanny.Services;

import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Parent;
import com.PI.safenanny.Repositories.BabySitterRepository;
import com.PI.safenanny.Repositories.ParentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ParentServiceImpl implements IParentService {
    @Autowired
    private  ParentRepository parentRepository;
    @Autowired
    private  BabySitterRepository babySitterRepository;

    @Override
    public Parent creer(Parent parent) {
        parent.sInscrire();
        return parentRepository.save(parent);
    }

    @Override
    public Parent modifier(Long id, Parent parent) {
        Parent existant = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent introuvable avec id: " + id));
        existant.setNom(parent.getNom());
        existant.setEmail(parent.getEmail());
        existant.setLatitude(parent.getLatitude());
        existant.setLongitude(parent.getLongitude());
        return parentRepository.save(existant);
    }

    @Override
    public void supprimer(Long id) {
        parentRepository.deleteById(id);
    }

    @Override
    public Optional<Parent> findById(Long id) {
        return parentRepository.findById(id);
    }

    @Override
    public List<Parent> findAll() {
        return parentRepository.findAll();
    }

    @Override
    public List<BabySitter> rechercherBabySitters(String critere) {
        return babySitterRepository.findByStatutVerification("VALIDE");
    }
}
