package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.GuildeDeQualification;
import com.PI.safenanny.Services.IGuildeDeQualificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/guildes")
@CrossOrigin(origins = "*")
public class GuildeDeQualificationController {
    @Autowired
    private IGuildeDeQualificationService guildeService;

    @GetMapping
    public ResponseEntity<List<GuildeDeQualification>> findAll() { return ResponseEntity.ok(guildeService.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<GuildeDeQualification> findById(@PathVariable Long id) {
        return guildeService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<GuildeDeQualification> creer(@RequestBody GuildeDeQualification guilde) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guildeService.creer(guilde));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuildeDeQualification> modifier(@PathVariable Long id, @RequestBody GuildeDeQualification guilde) {
        return ResponseEntity.ok(guildeService.modifier(id, guilde));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        guildeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
