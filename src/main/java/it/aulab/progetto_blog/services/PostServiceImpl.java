package it.aulab.progetto_blog.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.aulab.progetto_blog.dtos.PostDto;
import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.models.Post;
import it.aulab.progetto_blog.repositories.PostRepository;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    PostRepository postRepository; // Assuming you have a PostRepository interface for database operations

    @Autowired
    private ModelMapper mapper; 

    @Override
    public List<PostDto> readAll() {
        List<PostDto> dtos = new ArrayList<PostDto>();
        for(Post post : postRepository.findAll()){
            // Convert each Post entity to PostDto using ModelMapper
            // and add it to the list of dtos.
            dtos.add(mapper.map(post, PostDto.class));
        }
        return dtos; // Fetch all posts from the repository
    }

    @Override
    public PostDto read(long id) {
        Optional<Post> optPost = postRepository.findById(id);
        if (!optPost.isPresent())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post id: " + id + " not found");

        return mapper.map(optPost.get(), PostDto.class); // Return the post if found

    }

    @Override
    public PostDto create(Post post) {
        if (post.getPublishDate() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Publish date cannot be null or empty");

        return mapper.map(postRepository.save(post), PostDto.class); // Save the post to the repository and return it
    }

    @Override
    public PostDto update(long id, Post post) {
        if (postRepository.existsById(id)) {
            post.setId(id); // Set the ID of the post to update
            return mapper.map(postRepository.save(post), PostDto.class);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Post id: " + id + " not found for update");
        }

    }

    @Override
    public void delete(long id) {
        if (!postRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post id: " + id + " not found for deletion");
        
        Post post = postRepository.findById(id).get();

        List<Comment> comments = post.getComments();
        for(Comment comment : comments){
            comment.setPost(null); // Remove the association with the post
            ; // Delete the post
        }
        postRepository.deleteById(id);
    }
}
