package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Enfant;
import com.PI.safenanny.Services.IEnfantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enfants")

@CrossOrigin(origins = "*")
public class EnfantController {
    @Autowired
    private IEnfantService enfantService;

    @GetMapping("/{id}")
    public ResponseEntity<Enfant> findById(@PathVariable Long id) {
        return enfantService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Enfant>> findByParent(@PathVariable Long parentId) {
        return ResponseEntity.ok(enfantService.findByParentId(parentId));
    }

    @PostMapping
    public ResponseEntity<Enfant> creer(@RequestBody Enfant enfant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enfantService.creer(enfant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enfant> modifier(@PathVariable Long id, @RequestBody Enfant enfant) {
        return ResponseEntity.ok(enfantService.modifier(id, enfant));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        enfantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/fiche-urgence")
    public ResponseEntity<String> getFicheUrgence(@PathVariable Long id) {
        return ResponseEntity.ok(enfantService.getFicheUrgence(id));
    }
}
