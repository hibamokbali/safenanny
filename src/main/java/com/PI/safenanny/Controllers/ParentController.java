package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.BabySitter;
import com.PI.safenanny.Entities.Parent;
import com.PI.safenanny.Services.IParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/parents")
@CrossOrigin(origins = "*")
public class ParentController {
    @Autowired
    private IParentService parentService;

    @GetMapping
    public ResponseEntity<List<Parent>> findAll() { return ResponseEntity.ok(parentService.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Parent> findById(@PathVariable Long id) {
        return parentService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Parent> creer(@RequestBody Parent parent) {
        return ResponseEntity.status(HttpStatus.CREATED).body(parentService.creer(parent));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Parent> modifier(@PathVariable Long id, @RequestBody Parent parent) {
        return ResponseEntity.ok(parentService.modifier(id, parent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        parentService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/rechercher")
    public ResponseEntity<List<BabySitter>> rechercherBabySitters(@RequestParam(required = false) String critere) {
        return ResponseEntity.ok(parentService.rechercherBabySitters(critere));
    }
}
