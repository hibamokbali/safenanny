package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Qualification;
import com.PI.safenanny.Services.IQualificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/qualifications")

@CrossOrigin(origins = "*")
public class QualificationController {
    @Autowired
    private IQualificationService qualificationService;

    @PostMapping("/calculer")
    public ResponseEntity<Qualification> calculer(@RequestParam Long babySitterId, @RequestParam Long guildeId) {
        return ResponseEntity.ok(qualificationService.calculerEtSauvegarder(babySitterId, guildeId));
    }

    @GetMapping("/babysitter/{babySitterId}")
    public ResponseEntity<List<Qualification>> findByBabySitter(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(qualificationService.findByBabySitterId(babySitterId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Qualification> findById(@PathVariable Long id) {
        return qualificationService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/visibilite")
    public ResponseEntity<Void> toggleVisibilite(@PathVariable Long id, @RequestParam boolean visible) {
        qualificationService.toggleVisibilite(id, visible);
        return ResponseEntity.ok().build();
    }
}
