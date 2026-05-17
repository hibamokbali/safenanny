package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByExpediteurId(Long parentId);
    List<Message> findByDestinataireId(Long babySitterId);
    List<Message> findByDestinataireIdAndLuFalse(Long babySitterId);
    long countByDestinataireIdAndLuFalse(Long babySitterId);
}
