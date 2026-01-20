package com.stage.GestionGPS.Repositories;

import com.stage.GestionGPS.Entities.Responsable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResponsableRepository extends JpaRepository<Responsable, String> {
    Optional<Responsable> findByCodeBureau(String CodeBureau);

}
