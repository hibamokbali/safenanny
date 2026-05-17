package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Reservation;
import com.PI.safenanny.Services.IReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    @Autowired
    private IReservationService reservationService;

    @PostMapping
    public ResponseEntity<?> creer(@RequestBody Reservation reservation) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(reservationService.creer(reservation));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/disponibilite")
    public ResponseEntity<Boolean> verifierDisponibilite(
            @RequestParam Long babySitterId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime heureDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime heureFin) {
        return ResponseEntity.ok(
                reservationService.verifierDisponibilite(
                        babySitterId, date, heureDebut, heureFin));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> findById(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> modifier(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {
        return ResponseEntity.ok(reservationService.modifier(id, reservation));
    }

    @PatchMapping("/{id}/annuler")
    public ResponseEntity<Void> annuler(@PathVariable Long id) {
        reservationService.annuler(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/confirmer")
    public ResponseEntity<?> confirmer(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(reservationService.confirmer(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Reservation>> findByParent(@PathVariable Long parentId) {
        return ResponseEntity.ok(reservationService.findByParentId(parentId));
    }

    @GetMapping("/babysitter/{babySitterId}")
    public ResponseEntity<List<Reservation>> findByBabySitter(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(reservationService.findByBabySitterId(babySitterId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Reservation>> findByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(reservationService.findByStatut(statut));
    }

    @GetMapping("/{id}/commission")
    public ResponseEntity<BigDecimal> calculerCommission(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.calculerCommission(id));
    }

    @PostMapping("/{id}/contrat")
    public ResponseEntity<String> genererContrat(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.genererContrat(id));
    }

}
