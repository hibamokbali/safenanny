package com.PI.safenanny.Repositories;


import com.PI.safenanny.Entities.BabySitter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BabySitterRepository extends JpaRepository<BabySitter, Long> {

    List<BabySitter> findByStatutVerification(String statut);

    @Query("SELECT b FROM BabySitter b WHERE b.tarifHoraire BETWEEN :min AND :max")
    List<BabySitter> findByTarifHoraireBetween(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    @Query("SELECT b FROM BabySitter b WHERE b.guildeDeQualification.id = :guildeId")
    List<BabySitter> findByGuildeId(@Param("guildeId") Long guildeId);

    @Query("SELECT b FROM BabySitter b JOIN b.qualifications q WHERE q.niveau = :niveau")
    List<BabySitter> findByNiveauQualification(@Param("niveau") String niveau);
}
