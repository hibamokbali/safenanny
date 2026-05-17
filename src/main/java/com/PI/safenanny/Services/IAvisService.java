package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Avis;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IAvisService {
    Avis publier(Avis avis);
    List<Avis> findByBabySitterId(Long babySitterId);
    BigDecimal calculerMoyenne(Long babySitterId);
    Optional<Avis> findById(Long id);
    Optional<Avis> findBySessionGardeId(Long sessionGardeId);
}
