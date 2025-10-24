package com.projet.SpringDataRest.modele;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import java.util.List;

@RepositoryRestResource
public interface VoitureRepo extends CrudRepository<Voiture, Long> {

    // Sélectionnez les voitures par marque
    List<Voiture> findByMarque(@Param("marque")String marque);

    // Sélectionnez les voitures par couleur
    List<Voiture> findByCouleur(@Param("couleur")String couleur);

    // Sélectionnez les voitures par année
    List<Voiture> findByAnnee(@Param("annee")int annee);

    // Sélectionnez les voitures par marque ET modèle
    List<Voiture> findByMarqueAndModele(@Param("marque")String marque, @Param("modele")String modele);

    // Sélectionnez les voitures par marque OU couleur
    List<Voiture> findByMarqueOrCouleur(@Param("marque") String marque,
                                        @Param("couleur") String couleur);

    // Sélectionnez les voitures par marque et trier par année
    List<Voiture> findByMarqueOrderByAnneeAsc(@Param("marque") String marque);


    //Requete JPQL Personalisées :

    // Requête JPQL : toutes les voitures d'une marque donnée
    @Query("SELECT v FROM Voiture v WHERE v.marque = :marque")
    List<Voiture> chercherParMarque(@Param("marque") String marque);

    // Requête JPQL : voitures dont la marque se termine par une chaîne
    @Query("SELECT v FROM Voiture v WHERE v.marque LIKE %:marque")
    List<Voiture> findByMarqueEndsWith(@Param("marque") String marque);
}
