package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Avis;
import com.PI.safenanny.Services.IAvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/avis")

@CrossOrigin(origins = "*")
public class AvisController {
    @Autowired
    private IAvisService avisService;

    @PostMapping
    public ResponseEntity<Avis> publier(@RequestBody Avis avis) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avisService.publier(avis));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Avis> findById(@PathVariable Long id) {
        return avisService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/babysitter/{babySitterId}")
    public ResponseEntity<List<Avis>> findByBabySitter(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(avisService.findByBabySitterId(babySitterId));
    }

    @GetMapping("/babysitter/{babySitterId}/moyenne")
    public ResponseEntity<BigDecimal> calculerMoyenne(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(avisService.calculerMoyenne(babySitterId));
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<Avis> findBySession(@PathVariable Long sessionId) {
        return avisService.findBySessionGardeId(sessionId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
