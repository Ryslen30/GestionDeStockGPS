package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.EtatMateriel;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.TypeMateriel;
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

    @GetMapping("/materiels")
    public List<MaterielGPS> findAllMateriels(){
        return materielService.findAllMateriel();
    }

    @GetMapping("/materiels/etat")
    public List<MaterielGPS> findAllMaterielsEtat(@RequestParam EtatMateriel etatMateriel){
        return materielService.findMaterielByEtatMateriel(etatMateriel);
    }

    @PostMapping("/materiel")
    public boolean createMateriel(@RequestBody MaterielGPS materielGPS) {
        return materielService.createMateriel(materielGPS);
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
    public ResponseEntity<String> ChangeEtatMateriel(@RequestParam EtatMateriel etatMateriel, @PathVariable String NumSerie) {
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
    public List<MaterielGPS> findMaterielsByDirection(@PathVariable TypeMateriel type) {
        return materielService.findMaterielByType(type);
    }






}
