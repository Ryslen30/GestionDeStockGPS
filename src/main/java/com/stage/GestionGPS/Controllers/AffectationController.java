package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.Status;
import com.stage.GestionGPS.Repositories.AffectationRepository;
import com.stage.GestionGPS.Repositories.MaterielGPSRepository;
import com.stage.GestionGPS.Services.IAffectationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/affectations")
@CrossOrigin(origins = "*")
public class AffectationController {

    @Autowired
    private IAffectationService affectationService;

    @Autowired
    private MaterielGPSRepository materielGPSRepository;
    @Autowired
    private AffectationRepository affectationRepository;

    @GetMapping("/all")
    public List<Affectation> getAllAffectation() {
        return affectationService.getAllAffectations();
    }


    @PostMapping("/create/{materielId}")
    public ResponseEntity<?> createAffectation(
            @PathVariable String materielId,
            @RequestBody AffectationRequest request) {

        try {
            // Find the materiel
            MaterielGPS materielGPS = materielGPSRepository.findById(materielId)
                    .orElseThrow(() -> new RuntimeException("Materiel not found"));

            // Create affectation
            Affectation affectation = new Affectation();
            affectation.setDirection(request.getDirection());
            affectation.setStatus(Status.Active);
            affectation.setDateAffectation(new Date());

            // Save affectation (service will validate and handle everything)
            Affectation savedAffectation = affectationService.saveAffectation(affectation, materielGPS);

            return ResponseEntity.ok(savedAffectation);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

// DTO for request
class AffectationRequest {
    private String direction;

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }
}
