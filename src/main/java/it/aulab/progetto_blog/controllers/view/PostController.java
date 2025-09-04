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
import it.aulab.progetto_blog.models.Post;
import it.aulab.progetto_blog.services.AuthorService;
import it.aulab.progetto_blog.services.PostService;

@Controller
@RequestMapping("/posts")
public class PostController {

    @Autowired
    PostService postService;

    @Autowired
    AuthorService authorService; // Si necesitas acceder a los autores desde el controlador de posts.

    @GetMapping // Aquí puedes agregar métodos para manejar las solicitudes relacionadas con los
                // posts.
    public String index(Model viewModel) {

        viewModel.addAttribute("title", "Posts");
        viewModel.addAttribute("posts", postService.readAll()); // Añade la lista de posts al modelo para que esté
                                                                // disponible en la vista.
        return "posts"; // Regresa el nombre de la vista posts.html
    }

    @GetMapping("create") // Aquí puedes agregar métodos para manejar las solicitudes relacionadas con los
                          // posts.
    public String createPostView(Model viewModel) {

        viewModel.addAttribute("title", "Crea un nuevo Post");
        viewModel.addAttribute("post", new Post()); // Añade la lista de posts al modelo para que esté
        viewModel.addAttribute("authors", authorService.readAll()); // Añade la lista de autores al modelo para que esté
                                                                   // disponible en la vista.
        return "createPost"; // Regresa el nombre de la vista posts.html
    }

    @PostMapping
    public String createPost (@ModelAttribute("post") Post post) {
        // Aquí puedes agregar la lógica para crear un nuevo post.
        // Por ejemplo, podrías recibir los datos del formulario y llamar al servicio
        // para guardar el nuevo post.
        postService.create(post);
        // Después de crear el post, redirige a la lista de posts o a la vista de
        // detalles del nuevo post.
        return "redirect:/posts"; // Redirige a la lista de posts después de crear uno nuevo.

    }

    @GetMapping("edit/{id}")
    public String ediPostView(@PathVariable("id") long id, Model viewModel) {

        viewModel.addAttribute("title", "Edit Post");
        viewModel.addAttribute("post", postService.read(id)); // Añade el autor a editar al modelo para que esté
        viewModel.addAttribute("authors", authorService.readAll()); // Añade la lista de autores al modelo para que esté
                                                              // disponible en la vista.
        return "updatePost"; // Regresa el nombre de la vista editAuthor.html

    }

    @PostMapping("edit")
    public String upDatePost(@ModelAttribute("post") Post post) {

        postService.update(post.getId(), post); // Llama al servicio para actualizar el autor.
        return "redirect:/posts"; // Redirige a la lista de autores después de actualizar uno.

    }

    @GetMapping("remove/{id}")
    public String removePost(@PathVariable("id") long id) {
        postService.delete(id); // Llama al servicio para eliminar el post por su ID.
        return "redirect:/posts"; // Redirige a la lista de posts después de eliminar uno.
    }
}
