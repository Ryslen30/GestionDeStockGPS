package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Direction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DirectionRepository extends JpaRepository<Direction,String> {
    Optional<Direction> findByCode(String code);


}
