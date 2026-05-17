package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByParentId(Long parentId);


    List<Reservation> findByBabySitterId(Long babySitterId);

    List<Reservation> findByStatut(String statut);

    @Query("SELECT r FROM Reservation r WHERE r.babySitter.id = :babySitterId AND r.statut = :statut")
    List<Reservation> findByBabySitterIdAndStatut(@Param("babySitterId") Long babySitterId,
                                                   @Param("statut") String statut);

    @Query("SELECT r FROM Reservation r WHERE r.dateReservation BETWEEN :debut AND :fin")
    List<Reservation> findByDateBetween(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);

    // vérifier conflit horaire
    @Query("SELECT COUNT(r) > 0 FROM Reservation r " + "WHERE r.babySitter.id = :babySitterId " +
            "AND r.dateReservation = :date " +
            "AND r.statut NOT IN ('ANNULEE', 'REFUSEE') " +
            "AND (r.heureDebut < :heureFin AND r.heureFin > :heureDebut)")
    boolean existsConflitHoraire(
            @Param("babySitterId") Long babySitterId,
            @Param("date") LocalDate date,
            @Param("heureDebut") LocalTime heureDebut,
            @Param("heureFin") LocalTime heureFin);

}
