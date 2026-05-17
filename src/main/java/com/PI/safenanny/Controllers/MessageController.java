package com.PI.safenanny.Controllers;


import com.PI.safenanny.Entities.Message;
import com.PI.safenanny.Services.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {
    @Autowired
    private IMessageService messageService;

    @PostMapping
    public ResponseEntity<Message> envoyer(@RequestBody Message message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(messageService.envoyer(message));
    }

    @GetMapping("/expediteur/{parentId}")
    public ResponseEntity<List<Message>> findByExpediteur(@PathVariable Long parentId) {
        return ResponseEntity.ok(messageService.findByExpediteurId(parentId));
    }

    @GetMapping("/destinataire/{babySitterId}")
    public ResponseEntity<List<Message>> findByDestinataire(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(messageService.findByDestinataireId(babySitterId));
    }

    @GetMapping("/destinataire/{babySitterId}/non-lus")
    public ResponseEntity<List<Message>> findNonLus(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(messageService.findNonLusByDestinataire(babySitterId));
    }

    @GetMapping("/destinataire/{babySitterId}/count-non-lus")
    public ResponseEntity<Long> compterNonLus(@PathVariable Long babySitterId) {
        return ResponseEntity.ok(messageService.compterNonLus(babySitterId));
    }

    @PatchMapping("/{id}/lire")
    public ResponseEntity<Void> marquerCommeLu(@PathVariable Long id) {
        messageService.marquerCommeLu(id);
        return ResponseEntity.ok().build();
    }
}
