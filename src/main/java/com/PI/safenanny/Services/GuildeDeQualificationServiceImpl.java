package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.GuildeDeQualification;
import com.PI.safenanny.Repositories.GuildeDeQualificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class GuildeDeQualificationServiceImpl implements IGuildeDeQualificationService {
    @Autowired
    private GuildeDeQualificationRepository guildeRepository;

    @Override
    public GuildeDeQualification creer(GuildeDeQualification guilde) {
        return guildeRepository.save(guilde);
    }

    @Override
    public GuildeDeQualification modifier(Long id, GuildeDeQualification guilde) {
        GuildeDeQualification existante = guildeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guilde introuvable: " + id));
        existante.setNom(guilde.getNom());
        existante.setDescription(guilde.getDescription());
        return guildeRepository.save(existante);
    }

    @Override
    public void supprimer(Long id) {
        guildeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GuildeDeQualification> findAll() {
        return guildeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GuildeDeQualification> findById(Long id) {
        return guildeRepository.findById(id);
    }
}
