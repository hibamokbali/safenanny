package com.PI.safenanny.Controllers;

import com.PI.safenanny.Entities.Signalement;
import com.PI.safenanny.Services.ISignalementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/signalements")
@CrossOrigin(origins = "*")
public class SignalementController {
    @Autowired
    private ISignalementService signalementService;

    @PostMapping
    public ResponseEntity<Signalement> soumettre(@RequestBody Signalement signalement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(signalementService.soumettre(signalement));
    }

    @GetMapping
    public ResponseEntity<List<Signalement>> findAll() { return ResponseEntity.ok(signalementService.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Signalement> findById(@PathVariable Long id) {
        return signalementService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Signalement>> findByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(signalementService.findByStatut(statut));
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Signalement>> findByParent(@PathVariable Long parentId) {
        return ResponseEntity.ok(signalementService.findByParentId(parentId));
    }

    @PatchMapping("/{id}/traiter")
    public ResponseEntity<Signalement> traiter(@PathVariable Long id, @RequestParam Long adminId) {
        return ResponseEntity.ok(signalementService.traiter(id, adminId));
    }
}
