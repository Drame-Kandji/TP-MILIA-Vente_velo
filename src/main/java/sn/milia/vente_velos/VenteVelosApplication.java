package sn.milia.vente_velos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Titre et description affichés en haut de Swagger UI (/swagger-ui.html)
@OpenAPIDefinition(info = @Info(
        title = "API Vente de vélos - Projet JPA",
        version = "1.0",
        description = "Liste des employés, des produits et du stock restant (bases production et vente)"))
@SpringBootApplication
public class VenteVelosApplication {

	public static void main(String[] args) {
		SpringApplication.run(VenteVelosApplication.class, args);
	}

}
