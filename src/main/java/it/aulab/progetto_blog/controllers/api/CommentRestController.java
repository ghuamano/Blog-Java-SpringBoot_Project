package it.aulab.progetto_blog.controllers.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.aulab.progetto_blog.dtos.CommentDto;
import it.aulab.progetto_blog.models.Comment;
// import it.aulab.progetto_blog.repositories.CommentRepository;
import it.aulab.progetto_blog.services.CommentService;

@RestController
@RequestMapping("/api/comments") // Mapeamos la ruta base /comments para todos los métodos de este controlador.
public class CommentRestController {

    @Autowired
    CommentService commentService; // Inyectamos el servicio CommentService para manejar la lógica de negocio relacionada con los comentarios.

    @GetMapping
    public List<CommentDto> getAllComments() {
        return commentService.readAll();
    }

    @GetMapping("{id}")
    public CommentDto getCommentById(@PathVariable("id") long id) {
        return commentService.read(id); 
    }

    @PostMapping
    public CommentDto createComment(@RequestBody Comment comment){
        return commentService.create(comment);
    }

    @DeleteMapping("{id}")
    public void deleteComment(@PathVariable("id") long id) {
        commentService.delete(id);
    }

}
