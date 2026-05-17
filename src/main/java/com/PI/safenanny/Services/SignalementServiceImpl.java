package com.PI.safenanny.Services;

import com.PI.safenanny.Entities.Admin;
import com.PI.safenanny.Entities.Signalement;
import com.PI.safenanny.Repositories.AdminRepository;
import com.PI.safenanny.Repositories.SignalementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SignalementServiceImpl implements ISignalementService {
    @Autowired
    private SignalementRepository signalementRepository;
    @Autowired
    private AdminRepository adminRepository;
    public SignalementServiceImpl(
            SignalementRepository signalementRepository,
            AdminRepository adminRepository) {
        this.signalementRepository = signalementRepository;
        this.adminRepository = adminRepository;
    }
    @Override
    public Signalement soumettre(Signalement signalement) {
        signalement.soumettre();
        return signalementRepository.save(signalement);
    }

    @Override
    public Signalement traiter(Long id, Long adminId) {
        Signalement signalement = signalementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Signalement introuvable: " + id));
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin introuvable: " + adminId));
        signalement.setAdmin(admin);
        signalement.traiter();
        return signalementRepository.save(signalement);
    }

    @Override
    public List<Signalement> findAll() {
        return signalementRepository.findAll();
    }

    @Override
    public List<Signalement> findByStatut(String statut) {
        return signalementRepository.findByStatut(statut);
    }

    @Override
    public List<Signalement> findByParentId(Long parentId) {
        return signalementRepository.findByParentId(parentId);
    }

    @Override
    public Optional<Signalement> findById(Long id) {
        return signalementRepository.findById(id);
    }
}
