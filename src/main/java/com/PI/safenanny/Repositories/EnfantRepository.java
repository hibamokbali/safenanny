package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.Enfant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnfantRepository extends JpaRepository<Enfant, Long> {
    List<Enfant> findByParentId(Long parentId);
}
