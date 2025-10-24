package com.projet.SpringDataRest;

import com.projet.SpringDataRest.modele.Proprietaire;
import com.projet.SpringDataRest.modele.ProprietaireRepo;
import com.projet.SpringDataRest.modele.Voiture;
import com.projet.SpringDataRest.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class SpringDataRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataRestApplication.class, args);
	}
	@Autowired
	private VoitureRepo voitureRepo;

	@Autowired
	private ProprietaireRepo proprietaireRepo;

	@Bean
	@Profile("dev")

	CommandLineRunner runner() {
		return args -> {
			Proprietaire proprietaire1 = new Proprietaire("Ali", "Hassan");
			Proprietaire proprietaire2 = new Proprietaire("Najat", "Bani");

			proprietaireRepo.save(proprietaire1);
			proprietaireRepo.save(proprietaire2);

			Voiture v1 = new Voiture("Toyota", "Corolla", "Grise", "A-1-9090", 2018, 95000);
			v1.setProprietaire(proprietaire1);

			Voiture v2 = new Voiture("Ford", "Fiesta", "Rouge", "A-2-8090", 2015, 90000);
			v2.setProprietaire(proprietaire1);

			Voiture v3 = new Voiture("Honda", "CRV", "Bleu", "A-3-7090", 2016, 140000);
			v3.setProprietaire(proprietaire2);

			voitureRepo.save(v1);
			voitureRepo.save(v2);
			voitureRepo.save(v3);
			System.out.println("Données propriétaires + voitures insérées avec succès !");
		};
	}
}
