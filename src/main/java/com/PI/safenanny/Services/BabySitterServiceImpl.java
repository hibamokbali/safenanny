package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Reservation;
import com.PI.safenanny.Repositories.BabySitterRepository;
import com.PI.safenanny.Repositories.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

@Transactional
public class BabySitterServiceImpl implements IBabySitterService {
    @Autowired
    private  BabySitterRepository babySitterRepository;
    @Autowired
    private  ReservationRepository reservationRepository;

    @Override
    public BabySitter creer(BabySitter babySitter) {
        babySitter.sInscrire();
        return babySitterRepository.save(babySitter);
    }
    @Override
    public List<BabySitter> findProches(Double latitude, Double longitude, Double rayon) {
        List<BabySitter> toutes = babySitterRepository.findByStatutVerification("VALIDE");

        return toutes.stream()
                .filter(bs -> bs.getLatitude() != null && bs.getLongitude() != null)
                .filter(bs -> calculerDistance(latitude, longitude,
                        bs.getLatitude(), bs.getLongitude()) <= rayon)
                .sorted((a, b) -> Double.compare(
                        calculerDistance(latitude, longitude, a.getLatitude(), a.getLongitude()),
                        calculerDistance(latitude, longitude, b.getLatitude(), b.getLongitude())
                ))
                .collect(Collectors.toList());
    }

    private double calculerDistance(double lat1, double lon1,
                                    double lat2, double lon2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) *
                        Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
    }

    @Override
    public BabySitter modifier(Long id, BabySitter babySitter) {
        BabySitter existant = babySitterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BabySitter introuvable"));
        existant.setStatutVerification(babySitter.getStatutVerification());
        existant.setTarifHoraire(babySitter.getTarifHoraire());
        existant.setAnneeExperience(babySitter.getAnneeExperience());
        return babySitterRepository.save(existant);
    }

    @Override
    public void supprimer(Long id) {
        babySitterRepository.deleteById(id);
    }

    @Override
    public Optional<BabySitter> findById(Long id) {
        return babySitterRepository.findById(id);
    }

    @Override
    public List<BabySitter> findAll() {
        return babySitterRepository.findAll();
    }

    @Override
    public List<BabySitter> findByStatutVerification(String statut) {
        return babySitterRepository.findByStatutVerification(statut);
    }

    @Override
    public List<BabySitter> findByTarifHoraireBetween(BigDecimal min, BigDecimal max) {
        return babySitterRepository.findByTarifHoraireBetween(min, max);
    }

    @Override
    public List<BabySitter> findByNiveauQualification(String niveau) {
        return babySitterRepository.findByNiveauQualification(niveau);
    }

    @Override
    public void accepterReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + reservationId));
        reservation.confirmer();
        reservationRepository.save(reservation);
    }

    @Override
    public void refuserReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable: " + reservationId));
        reservation.setStatut("REFUSEE");
        reservationRepository.save(reservation);
    }
}
