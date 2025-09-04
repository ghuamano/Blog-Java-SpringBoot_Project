package it.aulab.progetto_blog;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProgettoBlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProgettoBlogApplication.class, args);
	}

	@Bean // Anotación para que el objeto ModelMapper sea un bean de Spring, lo que permite inyectarlo en otros componentes.
	//sirve para mappear objetos de dto a dao y viceversa
	public ModelMapper instanceModelMapper(){
		ModelMapper mapper = new ModelMapper();

		return mapper;
	}

}
