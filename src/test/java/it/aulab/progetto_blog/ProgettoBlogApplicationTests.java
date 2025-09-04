package it.aulab.progetto_blog;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.boot.test.context.SpringBootTest;

import it.aulab.progetto_blog.models.Author;
import it.aulab.progetto_blog.repositories.AuthorRepository;

//@SpringBootTest

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class ProgettoBlogApplicationTests {

	@Autowired
	AuthorRepository authorRepository;

	//Junit -> libreria per testare il codice, in questo caso, i repository.
	@BeforeEach
	void load() {
		Author a1 = new Author();
		a1.setName("Mario");
		a1.setSurname("Rossi");
		a1.setEmail("rossi@test.com");
		authorRepository.save(a1);

	}

	// @Test
	// void contextLoads() {
	// }

	@Test
	void findByName() {
		assertThat(authorRepository.findByName("Mario"))
		.extracting("name")
		.containsOnly("Mario");
	}

	@Test
	void authorsWithEffectiveNameTest() {
		assertThat(authorRepository.authorsWithEffectiveName())
		.extracting("name")
		.containsOnly("Mario");
	}

	@Test
	void authorsWithEffectiveNameNonNativeTest() {
		assertThat(authorRepository.authorsWithEffectiveNameNonNative())
		.extracting("name")
		.containsOnly("Mario");
	}

}
