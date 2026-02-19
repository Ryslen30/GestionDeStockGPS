package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.HistoriqueEtat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface historiqueEtatRepository extends JpaRepository<HistoriqueEtat,Long> {

    List<HistoriqueEtat> findByNumSerieOrderByDateChangementDesc(String numSerie);

}
