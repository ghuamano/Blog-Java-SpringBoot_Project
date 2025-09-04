package it.aulab.progetto_blog.controllers.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.models.Post;
import it.aulab.progetto_blog.services.CommentService;
import it.aulab.progetto_blog.services.PostService;

@Controller
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    CommentService commentService;

    @Autowired
    PostService postService;

    @GetMapping
    public String commentIndex(Model viewModel) {

        viewModel.addAttribute("title", "Comments");
        viewModel.addAttribute("comments", commentService.readAll()); // Añade la lista de comentarios al modelo para
                                                                      // que esté disponible en la vista.
        return "comments"; // Regresa el nombre de la vista comments.html
    }

    @GetMapping("create")
    public String createCommentView(Model viewModel) {
        viewModel.addAttribute("title", "Crea un nuovo Commento");
        viewModel.addAttribute("comment", new Comment()); // Añade un nuevo comentario al modelo para que esté
                                                          // disponible en la vista.
        viewModel.addAttribute("posts", postService.readAll()); // Añade la lista de posts al modelo para que esté
                                                                // disponible en la vista.
        return "createComment"; // Regresa el nombre de la vista createComment.html
    }

    @PostMapping
    public String createComment(@ModelAttribute("comment") Comment comment) {
        // Aquí puedes agregar la lógica para crear un nuevo post.
        // Por ejemplo, podrías recibir los datos del formulario y llamar al servicio
        // para guardar el nuevo post.
        commentService.create(comment);
        // Después de crear el post, redirige a la lista de posts o a la vista de
        // detalles del nuevo post.
        return "redirect:/comments"; // Redirige a la lista de posts después de crear uno nuevo.

    }

    @GetMapping("edit/{id}")
    public String editCommentView(@PathVariable("id") long id, Model viewModel) {

        viewModel.addAttribute("title", "Edit Comment");
        viewModel.addAttribute("comment", commentService.read(id)); // Añade el autor a editar al modelo para que esté
        viewModel.addAttribute("posts", postService.readAll()); // Añade la lista de autores al modelo para que
                                                                      // esté
        // disponible en la vista.
        return "updateComment"; // Regresa el nombre de la vista updateComment.html
    }

    @PostMapping("edit")
    public String upDateComment(@ModelAttribute("comment") Comment comment) {

        commentService.update(comment.getId(), comment); // Llama al servicio para actualizar el comentario.
        return "redirect:/comments"; // Redirige a la lista de comentarios después de actualizar uno nuevo.

    }

    @GetMapping("remove/{id}")
    public String removePost(@PathVariable("id") long id) {
        commentService.delete(id); // Llama al servicio para eliminar el post por su ID.
        return "redirect:/comments"; // Redirige a la lista de posts después de eliminar uno.
    }

}
