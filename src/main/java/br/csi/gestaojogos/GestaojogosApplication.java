package br.csi.gestaojogos;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.model.JogoRepository;
import br.csi.gestaojogos.model.Usuario;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestaojogosApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaojogosApplication.class, args);
	}
	@Bean
	public CommandLineRunner demo(JogoRepository repository){
		return (args) -> {
			Usuario u = new Usuario();
			u.setId(1L);
			repository.save(new Jogo("Teste", "Gen", "Plat", u));
		};
	}

}
