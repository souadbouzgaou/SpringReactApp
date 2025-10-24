package com.projet.SpringDataRest.web;

import com.projet.SpringDataRest.modele.Proprietaire;
import com.projet.SpringDataRest.service.ProprietaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/proprietaires")
public class ProprietaireController {

    @Autowired
    private ProprietaireService proprietaireService;

    // GET : récupérer tous les propriétaires
    @GetMapping
    public Iterable<Proprietaire> getProprietaires() {
        return proprietaireService.getAllProprietaires();
    }

    // GET : récupérer un propriétaire par ID
    @GetMapping("/{id}")
    public Proprietaire getProprietaire(@PathVariable Long id) {
        return proprietaireService.getProprietaireById(id)
                .orElseThrow(() -> new RuntimeException("Propriétaire non trouvé avec ID " + id));
    }

    // POST : ajouter un propriétaire
    @PostMapping
    public Proprietaire addProprietaire(@RequestBody Proprietaire proprietaire) {
        return proprietaireService.addProprietaire(proprietaire);
    }

    // PUT : modifier un propriétaire
    @PutMapping("/{id}")
    public Proprietaire updateProprietaire(@PathVariable Long id, @RequestBody Proprietaire updatedProprietaire) {
        return proprietaireService.updateProprietaire(id, updatedProprietaire);
    }

    // DELETE : supprimer un propriétaire
    @DeleteMapping("/{id}")
    public void deleteProprietaire(@PathVariable Long id) {
        proprietaireService.deleteProprietaire(id);
    }
}
