package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Direction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AffectationRepository extends JpaRepository<Affectation,String> ,
        JpaSpecificationExecutor<Affectation> {
    Optional<Affectation> findById(String Id);

    List<Affectation> findByDirection_Code(String code);
}
