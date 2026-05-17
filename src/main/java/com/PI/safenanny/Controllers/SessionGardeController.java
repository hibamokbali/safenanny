package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.SessionGarde;
import com.PI.safenanny.Services.ISessionGardeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions-garde")
@CrossOrigin(origins = "*")
public class SessionGardeController {
    @Autowired
    private ISessionGardeService sessionGardeService;

    @PostMapping("/ouvrir/{reservationId}")
    public ResponseEntity<SessionGarde> ouvrir(@PathVariable Long reservationId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionGardeService.ouvrir(reservationId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionGarde> findById(@PathVariable Long id) {
        return sessionGardeService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<SessionGarde> findByReservation(@PathVariable Long reservationId) {
        return sessionGardeService.findByReservationId(reservationId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SessionGarde> mettreAJour(@PathVariable Long id, @RequestBody SessionGarde sessionGarde) {
        return ResponseEntity.ok(sessionGardeService.mettreAJour(id, sessionGarde));
    }

    @GetMapping("/{id}/verifier-position")
    public ResponseEntity<Boolean> verifierPosition(@PathVariable Long id) {
        return ResponseEntity.ok(sessionGardeService.verifierPosition(id));
    }

    @PostMapping("/{id}/sos")
    public ResponseEntity<Void> declencherSOS(@PathVariable Long id) {
        sessionGardeService.declencherSOS(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/rapport")
    public ResponseEntity<String> genererRapport(@PathVariable Long id) {
        return ResponseEntity.ok(sessionGardeService.genererRapport(id));
    }
}
