package com.projet.SpringDataRest.service;

import com.projet.SpringDataRest.modele.Proprietaire;
import com.projet.SpringDataRest.modele.ProprietaireRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProprietaireService {

    @Autowired
    private ProprietaireRepo proprietaireRepo;

    public Iterable<Proprietaire> getAllProprietaires() {
        return proprietaireRepo.findAll();
    }

    public Optional<Proprietaire> getProprietaireById(Long id) {
        return proprietaireRepo.findById(id);
    }

    public Proprietaire addProprietaire(Proprietaire proprietaire) {
        return proprietaireRepo.save(proprietaire);
    }

    public Proprietaire updateProprietaire(Long id, Proprietaire updatedProprietaire) {
        return proprietaireRepo.findById(id)
                .map(p -> {
                    p.setNom(updatedProprietaire.getNom());
                    p.setPrenom(updatedProprietaire.getPrenom());
                    return proprietaireRepo.save(p);
                })
                .orElseThrow(() -> new RuntimeException("Propriétaire non trouvé avec ID " + id));
    }

    public void deleteProprietaire(Long id) {
        proprietaireRepo.deleteById(id);
    }
}
