package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Enfant;
import com.PI.safenanny.Repositories.EnfantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EnfantServiceImpl implements IEnfantService {
    @Autowired
    private  EnfantRepository enfantRepository;

    @Override
    public Enfant creer(Enfant enfant) {
        return enfantRepository.save(enfant);
    }

    @Override
    public Enfant modifier(Long id, Enfant enfant) {
        Enfant existant = enfantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable: " + id));
        existant.setPrenom(enfant.getPrenom());
        existant.setGroupeSanguin(enfant.getGroupeSanguin());
        existant.setAllergies(enfant.getAllergies());
        existant.setMedicaments(enfant.getMedicaments());
        return enfantRepository.save(existant);
    }

    @Override
    public void supprimer(Long id) {
        enfantRepository.deleteById(id);
    }

    @Override
    public List<Enfant> findByParentId(Long parentId) {
        return enfantRepository.findByParentId(parentId);
    }

    @Override
    public Optional<Enfant> findById(Long id) {
        return enfantRepository.findById(id);
    }

    @Override
    public String getFicheUrgence(Long id) {
        return enfantRepository.findById(id)
                .map(Enfant::getFicheUrgence)
                .orElseThrow(() -> new RuntimeException("Enfant introuvable: " + id));
    }
}
