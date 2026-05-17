package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Paiement;
import com.PI.safenanny.Services.IPaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "*")
public class PaiementController {
    @Autowired
    private IPaiementService paiementService;

    @PostMapping
    public ResponseEntity<Paiement> creer(@RequestBody Paiement paiement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paiementService.creer(paiement));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> findById(@PathVariable Long id) {
        return paiementService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<Paiement> findByReservation(@PathVariable Long reservationId) {
        return paiementService.findByReservationId(reservationId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Paiement>> findByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(paiementService.findByStatut(statut));
    }

    @PatchMapping("/{id}/bloquer")
    public ResponseEntity<Paiement> bloquer(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.bloquerMontant(id));
    }

    @PatchMapping("/{id}/liberer")
    public ResponseEntity<Paiement> liberer(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.libererPaiement(id));
    }
}
