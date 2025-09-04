package it.aulab.progetto_blog.services;

import java.util.List;

import it.aulab.progetto_blog.dtos.CommentDto;
import it.aulab.progetto_blog.models.Comment;


public interface CommentService {

    List<CommentDto> readAll();
    CommentDto read (long id);
    List<CommentDto> read(String email);
    CommentDto create (Comment comment);
    CommentDto update (long id, Comment comment);
    void delete (long id);

}
