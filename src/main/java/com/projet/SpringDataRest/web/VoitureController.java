package com.projet.SpringDataRest.web;

import com.projet.SpringDataRest.modele.Voiture;
import com.projet.SpringDataRest.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins="http://localhost:3000")
@RequestMapping("/voitures")
public class VoitureController {

    @Autowired
    private VoitureService voitureService;

    // GET toutes les voitures
    @GetMapping
    public Iterable<Voiture> getVoitures() {
        return voitureService.getAllVoitures();
    }

    // GET voiture par ID
    @GetMapping("/{id}")
    public Voiture getVoiture(@PathVariable Long id) {
        return voitureService.getVoitureById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée"));
    }

    // POST : ajouter une voiture
    @PostMapping
    public Voiture addVoiture(@RequestBody Voiture voiture) {
        return voitureService.addVoiture(voiture);
    }

    // PUT : mettre à jour une voiture
    @PutMapping("/{id}")
    public Voiture updateVoiture(@PathVariable Long id, @RequestBody Voiture updatedVoiture) {
        return voitureService.updateVoiture(id, updatedVoiture);
    }

    // DELETE : supprimer une voiture
    @DeleteMapping("/{id}")
    public void deleteVoiture(@PathVariable Long id) {
        voitureService.deleteVoiture(id);
    }
}
