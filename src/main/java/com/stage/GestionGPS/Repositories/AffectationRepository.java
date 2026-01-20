package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.Affectation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AffectationRepository extends JpaRepository<Affectation,String> {
    Optional<Affectation> findById(String Id);
}
