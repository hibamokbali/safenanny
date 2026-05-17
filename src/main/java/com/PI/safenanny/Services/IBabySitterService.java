package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.BabySitter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IBabySitterService {
    BabySitter creer(BabySitter babySitter);
    BabySitter modifier(Long id, BabySitter babySitter);
    void supprimer(Long id);
    Optional<BabySitter> findById(Long id);
    List<BabySitter> findAll();
    List<BabySitter> findByStatutVerification(String statut);
    List<BabySitter> findByTarifHoraireBetween(BigDecimal min, BigDecimal max);
    List<BabySitter> findByNiveauQualification(String niveau);
    void accepterReservation(Long reservationId);
    void refuserReservation(Long reservationId);
    List<BabySitter> findProches(Double latitude, Double longitude, Double rayon);
}
