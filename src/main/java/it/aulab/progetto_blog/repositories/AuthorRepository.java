package it.aulab.progetto_blog.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import it.aulab.progetto_blog.models.Author;

public interface AuthorRepository extends ListCrudRepository <Author, Long> {

    //Drived Query

    //FindBy___ corresponde a una query de ricerca, donde ___ es el nombre del campo que se busca, en este caso "name"  que es la propiedad que existe en la clase author (exactamente igual), 
    List<Author> findByName(String firstname); //findByName è un metodo che cerca gli autori per nome. Il nome del metodo deve essere in camel case e deve iniziare con "findBy" seguito dal nome della proprietà da cercare. In questo caso, la proprietà è "name". Quindi, il metodo cerca gli autori il cui nome corrisponde al valore passato come argomento.

    List<Author> findBySurname(String surname); //findBySurname è un metodo che cerca gli autori per cognome. Il nome del metodo deve essere in camel case e deve iniziare con "findBy" seguito dal nome della proprietà da cercare. In questo caso, la proprietà è "surname". Quindi, il metodo cerca gli autori il cui cognome corrisponde al valore passato come argomento.
    List<Author> findByNameAndSurname(String firstname, String lastname);//findByEmail è un metodo che cerca gli autori per email. Il nome del metodo deve essere in camel case e deve iniziare con "findBy" seguito dal nome della proprietà da cercare. In questo caso, la proprietà è "email". Quindi, il metodo cerca gli autori la cui email corrisponde al valore passato come argomento.
    List<Author> findByEmail(String email);

    //query native en Lenguaje SQL natural

    @Query(value = "SELECT * FROM authors a WHERE a.firstname = 'Mario'", nativeQuery = true)
    List<Author> authorsWithEffectiveName();

    //query non native escrita en sql y mezclada  con oop.
    @Query("SELECT a FROM Author a WHERE a.name = 'Mario'")
    List<Author> authorsWithEffectiveNameNonNative(); //query non native scritta in sql e mescolata con oop. In questo caso, la query è scritta in JPQL (Java Persistence Query Language), che è un linguaggio di query orientato agli oggetti. La sintassi è simile a SQL, ma utilizza le entità e le proprietà delle entità invece delle tabelle e delle colonne del database. In questo caso, la query seleziona tutti gli autori (a) dalla tabella degli autori (Author) dove il nome dell'autore è 'Mario'.

}
