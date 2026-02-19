package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.*;
import com.stage.GestionGPS.Repositories.AffectationRepository;
import com.stage.GestionGPS.Repositories.DirectionRepository;
import com.stage.GestionGPS.Repositories.MaterielGPSRepository;
import com.stage.GestionGPS.Services.IAffectationService;
import com.stage.GestionGPS.Services.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    @Autowired
    private DirectionRepository directionRepository;

    @Autowired
    private PdfService pdfService;

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> exportPdf(@PathVariable String id) {

        Affectation a = affectationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation introuvable"));

        byte[] pdf = pdfService.generateAffectationPdf(a);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=bon-affectation-" + id + ".pdf")
                .body(pdf);
    }

    @GetMapping("/all")
    public List<Affectation> getAllAffectation() {
        return affectationService.getAllAffectations();
    }

    @GetMapping("/{code}")
    public List<Affectation> getAffectationByCode(@PathVariable String code) {
        return affectationService.getAffectationByDirection(code);
    }
    @GetMapping("/search")
    public List<Affectation> search(
            @RequestParam(required = false) String materielNumSerie,
            @RequestParam(required = false) String directionCode,
            @RequestParam(required = false) String responsableCode,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date dateTo
    ) {
        return affectationService.search(materielNumSerie,directionCode, responsableCode, dateFrom, dateTo, status);
    }

    @PostMapping("/create/{materielId}/{Code}")
    public ResponseEntity<?> createAffectation(
            @PathVariable String materielId,
            @PathVariable String Code) {

        try {
            // Find the materiel
            MaterielGPS materielGPS = materielGPSRepository.findByNumSerie(materielId)
                    .orElseThrow(() -> new RuntimeException("Materiel not found"));

            // Find the direction
            Direction direction = directionRepository.findByCode(Code)
                    .orElseThrow(() -> new RuntimeException("Direction not found"));

            // Create affectation
            Affectation affectation = new Affectation();

            // Save affectation
            Affectation savedAffectation = affectationService.saveAffectation(affectation, materielGPS, direction);

            return ResponseEntity.ok(savedAffectation);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/terminer/{id}/{etat}")
    public ResponseEntity<Map<String, String>> terminerAffectation(@PathVariable String id, @PathVariable int etat) {
        try {
            affectationService.TerminateAffectation(id,etat);

            // Send a structured JSON response
            Map<String, String> response = new HashMap<>();
            response.put("message", "Affectation marked as Terminée");

            return ResponseEntity.ok(response);  // Ensure you return a JSON response
        } catch (Exception e) {
            // If there’s an error, return a JSON response with an error message
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Error updating affectation status"));
        }
    }


}
