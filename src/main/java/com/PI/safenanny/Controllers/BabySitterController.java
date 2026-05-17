package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Services.IBabySitterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/babysitters")
@CrossOrigin(origins = "*")
public class BabySitterController {
    @Autowired
    private IBabySitterService babySitterService;

    @GetMapping
    public ResponseEntity<List<BabySitter>> findAll() { return ResponseEntity.ok(babySitterService.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<BabySitter> findById(@PathVariable Long id) {
        return babySitterService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BabySitter> creer(@RequestBody BabySitter babySitter) {
        return ResponseEntity.status(HttpStatus.CREATED).body(babySitterService.creer(babySitter));
    }
    @GetMapping("/proches")
    public ResponseEntity<List<BabySitter>> findProches(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "50") Double rayon) {
        return ResponseEntity.ok(
                babySitterService.findProches(latitude, longitude, rayon)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<BabySitter> modifier(
            @PathVariable Long id,
            @RequestBody BabySitter babySitter) {
        return ResponseEntity.ok(babySitterService.modifier(id, babySitter));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        babySitterService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<BabySitter>> findByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(babySitterService.findByStatutVerification(statut));
    }

    @GetMapping("/tarif")
    public ResponseEntity<List<BabySitter>> findByTarif(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return ResponseEntity.ok(babySitterService.findByTarifHoraireBetween(min, max));
    }

    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<BabySitter>> findByNiveau(@PathVariable String niveau) {
        return ResponseEntity.ok(babySitterService.findByNiveauQualification(niveau));
    }

    @PostMapping("/{id}/accepter-reservation/{reservationId}")
    public ResponseEntity<Void> accepterReservation(@PathVariable Long id, @PathVariable Long reservationId) {
        babySitterService.accepterReservation(reservationId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/refuser-reservation/{reservationId}")
    public ResponseEntity<Void> refuserReservation(@PathVariable Long id, @PathVariable Long reservationId) {
        babySitterService.refuserReservation(reservationId);
        return ResponseEntity.ok().build();
    }
}
