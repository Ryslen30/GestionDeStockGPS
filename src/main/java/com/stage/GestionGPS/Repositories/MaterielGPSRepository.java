package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.EtatMateriel;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.TypeMateriel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaterielGPSRepository extends JpaRepository<MaterielGPS,String> {
    Optional<MaterielGPS> findByNumSerie(String NumSerie);
    List<MaterielGPS> findByEtatMateriel(EtatMateriel etatMateriel);
    List<MaterielGPS> findMaterielByDirectionActuelle(String directionActuelle);
    List<MaterielGPS> findByType(TypeMateriel type);






}
