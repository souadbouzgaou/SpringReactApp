package com.projet.SpringDataRest.service;

import com.projet.SpringDataRest.modele.Voiture;
import com.projet.SpringDataRest.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VoitureService {

    @Autowired
    private VoitureRepo voitureRepo;

    public Iterable<Voiture> getAllVoitures() {
        return voitureRepo.findAll();
    }

    public Optional<Voiture> getVoitureById(Long id) {
        return voitureRepo.findById(id);
    }

    public Voiture addVoiture(Voiture voiture) {
        return voitureRepo.save(voiture);
    }

    public Voiture updateVoiture(Long id, Voiture updatedVoiture) {
        return voitureRepo.findById(id)
                .map(v -> {
                    v.setMarque(updatedVoiture.getMarque());
                    v.setModele(updatedVoiture.getModele());
                    v.setCouleur(updatedVoiture.getCouleur());
                    v.setImmatricule(updatedVoiture.getImmatricule());
                    v.setAnnee(updatedVoiture.getAnnee());
                    v.setPrix(updatedVoiture.getPrix());
                    return voitureRepo.save(v);
                })
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée avec ID " + id));
    }

    public void deleteVoiture(Long id) {
        voitureRepo.deleteById(id);
    }
}
