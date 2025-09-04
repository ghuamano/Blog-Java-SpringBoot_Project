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

import org.springframework.web.bind.annotation.RestController;

import it.aulab.progetto_blog.dtos.PostDto;
import it.aulab.progetto_blog.models.Post;

import it.aulab.progetto_blog.services.PostService;


@RestController
@RequestMapping("/api/posts") // Mapeamos la ruta base /posts para todos los métodos de este controlador.
public class PostRestController {

    @Autowired
    PostService postService; // Inyectamos el servicio PostService para manejar la lógica de negocio relacionada con los posts.


    // Aquí puedes agregar métodos para manejar las operaciones CRUD de los posts.

    //@RequestMapping(method = RequestMethod.GET) -- ya no es necesario usar @ResponseBody porque estamos usando @RestController, que maneja la serialización a JSON automáticamente.
    //public @ResponseBody List<Post> getAllPosts(){
    @GetMapping
    public List<PostDto> getAllPosts() {
        return postService.readAll(); // Llama al servicio PostService para obtener una lista de todos los posts.
    
    }

    @GetMapping("{id}") // Mapeamos la ruta /posts/{id} a este método, que se ejecutará cuando se acceda a esa ruta con el método GET.
    public PostDto getPostById (@PathVariable ("id") long id){
        return postService.read(id); // Busca un post por su ID y devuelve el post encontrado o lanza una excepción si no se encuentra.
    }

    //@RequestMapping(method= RequestMethod.POST)
    @PostMapping
    //public @ResponseBody Post createPost(@RequestBody Post post){
    public PostDto createPost(@RequestBody Post post) {
        return postService.create(post); // Llama al servicio PostService para crear un nuevo post y devuelve el post creado.
    }

    @PutMapping("/{id}") // Mapeamos la ruta /posts/{id} a este método, que se ejecutará cuando se acceda a esa ruta con el método PUT.
    public PostDto updatePost(@PathVariable("id") long id, @RequestBody Post post) {
        return postService.update(id, post); // Llama al servicio PostService para actualizar un post existente y devuelve el post actualizado.

    }

    @DeleteMapping("/{id}") // Mapeamos la ruta /posts/{id} a este método, que se ejecutará cuando se acceda a esa ruta con el método DELETE.
    public void deletePost(@PathVariable("id") long id) {
        postService.delete(id); // Llama al servicio PostService para eliminar un post por su ID.
    }
    
}
