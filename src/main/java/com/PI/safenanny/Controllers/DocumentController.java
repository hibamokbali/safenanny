package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Document;
import com.PI.safenanny.Services.IDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {
    @Autowired
    private IDocumentService documentService;

    @PostMapping
    public ResponseEntity<?> soumettre(@RequestBody Document document) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(documentService.soumettre(document));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Document> findById(@PathVariable Long id) {
        return documentService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/babysitter/{babySitterId}")
    public ResponseEntity<List<Document>> findByBabySitter(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(documentService.findByBabySitterId(babySitterId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Document>> findByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(documentService.findByStatut(statut));
    }

    @PatchMapping("/{id}/valider")
    public ResponseEntity<Document> valider(@PathVariable Long id, @RequestParam Long adminId) {
        return ResponseEntity.ok(documentService.valider(id, adminId));
    }

    @PatchMapping("/{id}/rejeter")
    public ResponseEntity<Document> rejeter(@PathVariable Long id, @RequestParam Long adminId) {
        return ResponseEntity.ok(documentService.rejeter(id, adminId));
    }


}
