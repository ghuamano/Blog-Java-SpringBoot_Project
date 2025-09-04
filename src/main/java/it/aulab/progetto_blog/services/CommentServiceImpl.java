package it.aulab.progetto_blog.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import it.aulab.progetto_blog.dtos.CommentDto;
import it.aulab.progetto_blog.models.Comment;
import it.aulab.progetto_blog.repositories.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService{
    
    @Autowired
    CommentRepository commentRepository;

    @Autowired
    private ModelMapper mapper; 

    @Override
    public List<CommentDto> readAll() {
        List<CommentDto> dtos = new ArrayList<CommentDto>();  
        for(Comment comment : commentRepository.findAll()){
            // Convert each Comment entity to CommentDto using ModelMapper
            // and add it to the list of dtos.
            dtos.add(mapper.map(comment, CommentDto.class));
        }
        return dtos; // Fetch all comments from the repository
    }

    @Override
    public CommentDto read(long id) {
        Optional <Comment> optComment = commentRepository.findById(id);
        if (!optComment.isPresent()) throw new ResponseStatusException(HttpStatus.NOT_FOUND ,"Comment with id " + id + " does not exist"); // Throw an exception if not found
        
        return mapper.map(optComment.get(), CommentDto.class); // Convert the found Comment entity to CommentDto using ModelMapper

    }

    @Override
    public List<CommentDto> read(String email) {
        if (email == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email cannot be null or empty");
        List<CommentDto> dtos = new ArrayList<CommentDto>();
        for (Comment comment : commentRepository.findByEmail(email)){
            dtos.add(mapper.map(comment, CommentDto.class)); // Convert each Comment entity to CommentDto using ModelMapper
        }
        return dtos; // Fetch comments by email from the repository
    }

    @Override
    public CommentDto create(Comment comment) {
        if (comment.getEmail() == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email cannot be null or empty");
        return mapper.map(commentRepository.save(comment), CommentDto.class); // Save the comment to the repository
    }

    @Override
    public CommentDto update(long id, Comment comment) {
        if( !commentRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comment with id " + id + " does not exist");
        comment.setId(id); // Set the ID of the comment to update
        return mapper.map(commentRepository.save(comment), CommentDto.class); // Save the updated comment to the repository
    }

    @Override
    public void delete(long id) {
        if (!commentRepository.existsById(id)) throw new RuntimeException("Comment with id " + id + " does not exist");
        
        commentRepository.deleteById(id);
        
    } 
    


}
