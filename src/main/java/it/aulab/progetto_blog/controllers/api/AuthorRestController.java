package it.aulab.progetto_blog.controllers.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

import it.aulab.progetto_blog.dtos.AuthorDto;
import it.aulab.progetto_blog.models.Author;



import it.aulab.progetto_blog.services.AuthorService;

@RestController // Usamos @RestController para que los métodos devuelvan directamente el cuerpo de la respuesta en formato JSON.
@RequestMapping("/api/authors") // Mapeamos la ruta base /authors para todos los métodos de este controlador.
public class AuthorRestController {

    // @Autowired
    // AuthorRepository authorRepository;

    @Autowired
    AuthorService authorService; // Inyectamos el servicio AuthorService para manejar la lógica de negocio relacionada con los autores.

    @RequestMapping(method = RequestMethod.GET) // Mapeamos la ruta /authors a este método, que se
                                                // ejecutará cuando se acceda a esa ruta. Este
                                                // método devuelve una lista de todos los autores en
                                                // formato JSON.
    //public @ResponseBody List<Author> getAllAuthors() { --Esta anotación @ResponseBody no es necesaria ya que  estamos usando la notación @RestController, que ya maneja la serialización a JSON automáticamente.
    @GetMapping // Usamos @GetMapping para simplificar la anotación y hacerla más legible. Mapeamos la ruta /authors a este método, que se ejecutará cuando se acceda a esa ruta con el método GET.
    public List<AuthorDto> getAllAuthors() {
        return authorService.readAll(); // Llama al servicio AuthorService para obtener una lista de todos los autores.
    }

    //@RequestMapping(value="/{id}", method = RequestMethod.GET) // Mapeamos la ruta /authors/{id} a este método, que se
    //public @ResponseBody Author getAuthorById(@PathVariable("id") long id) {
    @GetMapping("{id}") // Usamos @GetMapping para simplificar la anotación y hacerla más legible. Mapeamos la ruta /authors/{id} a este método, que se ejecutará cuando se acceda a esa ruta con el método GET.
    public AuthorDto getAuthorById(@PathVariable("id") long id) {
        return authorService.read(id);   // Busca un autor por su ID y devuelve el autor encontrado o null si no se encuentra.
    }

    //@RequestMapping(method = RequestMethod.POST) // Mapeamos la ruta /authors a este método, que se ejecutará cuando se
                                                 // acceda a esa ruta con el método POST. Este método guarda un nuevo
                                                 // autor en la base de datos.
    //public @ResponseBody Author saveAuthor(Author author) {
    @PostMapping
    public AuthorDto createAuthor(@RequestBody Author author) {
        return authorService.create(author); // Llama al servicio AuthorService para guardar un nuevo autor en la base de datos y devuelve el autor guardado.
    }
    
    @PutMapping("/{id}") // Mapeamos la ruta /authors/{id} a este método, ejecutará cuando se acceda con el método PUT.
    public AuthorDto updateAuthor(@PathVariable("id") long id, @RequestBody Author author){

        return authorService.update(id, author); // Llama al servicio AuthorService para actualizar un autor existente por su ID y devuelve el autor actualizado.
    }

    @DeleteMapping("/{id}")
    public void deleteAuthor (@PathVariable("id") long id) {
        
        authorService.delete(id); // Llama al servicio AuthorService para eliminar el autor por su ID.);
    }

}
