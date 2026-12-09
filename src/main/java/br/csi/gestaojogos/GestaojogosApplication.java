package br.csi.gestaojogos;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.model.JogoRepository;
import br.csi.gestaojogos.model.Usuario;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SecurityScheme(
		name = "bearerAuth",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer",
		bearerFormat = "JWT"
)

@OpenAPIDefinition(
		info = @Info(
				title = "API de Gestão de Jogos",
				version = "1.0",
				description = "Documentação da API para gerenciamento de acervo de jogos e usuários",
				contact = @Contact(name = "Suporte Gestão de Jogos", email = "suporte@gestaojogos.com")
		)
)

@SpringBootApplication
public class GestaojogosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaojogosApplication.class, args);
	}

}
