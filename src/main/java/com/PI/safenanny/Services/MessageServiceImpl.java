package com.PI.safenanny.Services;


import com.PI.safenanny.Entities.Message;
import com.PI.safenanny.Repositories.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service

@Transactional
public class MessageServiceImpl implements IMessageService {
    @Autowired
    private MessageRepository messageRepository;

    @Override
    public Message envoyer(Message message) {
        message.envoyer();
        return messageRepository.save(message);
    }

    @Override
    public List<Message> findByExpediteurId(Long parentId) {
        return messageRepository.findByExpediteurId(parentId);
    }

    @Override
    public List<Message> findByDestinataireId(Long babySitterId) {
        return messageRepository.findByDestinataireId(babySitterId);
    }

    @Override
    public List<Message> findNonLusByDestinataire(Long babySitterId) {
        return messageRepository.findByDestinataireIdAndLuFalse(babySitterId);
    }

    @Override
    public long compterNonLus(Long babySitterId) {
        return messageRepository.countByDestinataireIdAndLuFalse(babySitterId);
    }

    @Override
    public void marquerCommeLu(Long id) {
        Message message = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message introuvable: " + id));
        message.setLu(true);
        messageRepository.save(message);
    }

    @Override
    public Optional<Message> findById(Long id) {
        return messageRepository.findById(id);
    }
}
