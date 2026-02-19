package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.EtatMateriel;
import com.stage.GestionGPS.Entities.HistoriqueEtat;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.TypeMateriel;
import com.stage.GestionGPS.Repositories.historiqueEtatRepository;
import com.stage.GestionGPS.Services.IMaterielService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class MaterielGPSController {

    @Autowired
    IMaterielService materielService;
    @Autowired
    private historiqueEtatRepository historiqueEtatRepository;

    @GetMapping("/materiels")
    public List<MaterielGPS> findAllMateriels(){
        return materielService.findAllMateriel();
    }

    @GetMapping("/materiels/etat")
    public List<MaterielGPS> findAllMaterielsEtat(@RequestParam int etatMateriel){
        return materielService.findMaterielByEtatMateriel(etatMateriel);
    }

    @PostMapping("/materiels")
    public ResponseEntity<?> createMateriel(@RequestBody MaterielGPS materielGPS) {
        try {
            materielService.createMateriel(materielGPS);
            return ResponseEntity.ok("Matériel créé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @DeleteMapping("/materiels/{NumSerie}")
    public boolean deleteMateriel(@PathVariable String NumSerie) {
        return materielService.deleteMateriel(NumSerie);
    }

    @GetMapping("/materiels/{NumSerie}")
    public Optional<MaterielGPS> findMaterielById(@PathVariable String NumSerie) {
        return materielService.findMaterielByNumSerie(NumSerie);
    }

    @PutMapping("/materiels/{NumSerie}/etat")
    public ResponseEntity<String> ChangeEtatMateriel(@RequestParam int etatMateriel, @PathVariable String NumSerie) {
        boolean updated = materielService.ChangeEtatMateriel(etatMateriel, NumSerie);

        if (updated) {
            return ResponseEntity.ok("Etat materiel changed successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Materiel not found with numSerie: " + NumSerie);
        }
    }

    @GetMapping("/materiels/directions/{direction}")
    public List<MaterielGPS> findMaterielsByDirection(@PathVariable String direction) {
        return materielService.findMaerielByDirectionActuelle(direction);
    }

    @GetMapping("/materiels/types/{type}")
    public List<MaterielGPS> findMaterielsByType(@PathVariable int type) {
        return materielService.findMaterielByType(type);
    }


    @GetMapping("/materiels/{numSerie}/historique")
    public List<HistoriqueEtat> getHistorique(@PathVariable String numSerie) {
        return historiqueEtatRepository.findByNumSerieOrderByDateChangementDesc(numSerie);
    }





}
