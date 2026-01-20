package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.MaterielGPS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MaterielGPSRepository extends JpaRepository<MaterielGPS,String> {
    Optional<MaterielGPS> findByNumSerie(String NumSerie);

}
