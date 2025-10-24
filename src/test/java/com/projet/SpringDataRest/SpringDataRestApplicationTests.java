package com.projet.SpringDataRest;

import static org.assertj.core.api.Assertions.assertThat;

import com.projet.SpringDataRest.web.VoitureController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// ✅ Indique que c’est une classe de test Spring Boot
@SpringBootTest
class SpringDataRestApplicationTests {

	@Autowired
	private VoitureController voitureController;

	@Test
	void contextLoads() {
		// ✅ Vérifie que le contrôleur est bien injecté dans le contexte Spring
		assertThat(voitureController).isNotNull();
	}
}
