package it.aulab.progetto_blog.controllers.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import it.aulab.progetto_blog.models.Author;

import it.aulab.progetto_blog.services.AuthorService;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @GetMapping
    public String AuthorIndex(Model viewModel) {

        viewModel.addAttribute("title", "Authors");
        viewModel.addAttribute("authors", authorService.readAll()); // Añade la lista de autores al modelo para que esté
                                                                    // disponible en la vista.

        return "authors";// regresa el nombre de la vista authors.html
    }

    @GetMapping("create") // mapeada para las rutas create
    public String createAuthorView(Model viewModel) {

        viewModel.addAttribute("title", "Create new Autor");
        viewModel.addAttribute("author", new Author()); // Añade la lista de autores al modelo para que esté disponible
                                                        // en la vista.
        return "createAuthor";//
    }

    @PostMapping
    public String createAuthor(@ModelAttribute("author") Author author) {

        authorService.create(author); // Llama al servicio para crear un nuevo autor.
        return "redirect:/authors"; // Redirige a la lista de autores después de crear uno nuevo.

    }

    @GetMapping("remove/{id}")
    public String removeAuthor (@PathVariable("id") long id) {

        authorService.delete(id); // Llama al servicio para eliminar el autor por su ID.
        return "redirect:/authors"; // Redirige a la lista de autores después de eliminar uno.
    }

    @GetMapping("edit/{id}")
    public String editAuthorView(@PathVariable("id") long id, Model viewModel) {

        viewModel.addAttribute("title", "Edit Author");
        viewModel.addAttribute("author", authorService.read(id)); // Añade el autor a editar al modelo para que esté disponible en la vista.
        return "updateAuthor"; // Regresa el nombre de la vista editAuthor.html

    }

    @PostMapping("edit")
    public String upDateAuthor(@ModelAttribute("author") Author author) {

        authorService.update(author.getId(), author); // Llama al servicio para actualizar el autor.
        return "redirect:/authors"; // Redirige a la lista de autores después de actualizar uno.

    }

    

}