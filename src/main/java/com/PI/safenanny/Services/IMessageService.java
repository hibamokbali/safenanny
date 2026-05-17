package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Message;

import java.util.List;
import java.util.Optional;

public interface IMessageService {
    Message envoyer(Message message);
    List<Message> findByExpediteurId(Long parentId);
    List<Message> findByDestinataireId(Long babySitterId);
    List<Message> findNonLusByDestinataire(Long babySitterId);
    long compterNonLus(Long babySitterId);
    void marquerCommeLu(Long id);
    Optional<Message> findById(Long id);
}
