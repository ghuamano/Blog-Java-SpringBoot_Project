
package it.aulab.progetto_blog.services;

import java.util.List;

import it.aulab.progetto_blog.dtos.AuthorDto;
import it.aulab.progetto_blog.models.Author;


public interface AuthorService {

    List<AuthorDto> readAll();
    AuthorDto read (long id);
    List<AuthorDto> read (String email);
    List<AuthorDto> read (String firstname, String lastname);
    AuthorDto create (Author author);
    AuthorDto update (long id, Author author);
    void delete (long id);


}
