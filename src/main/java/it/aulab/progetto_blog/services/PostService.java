package it.aulab.progetto_blog.services;

import java.util.List;

import it.aulab.progetto_blog.dtos.PostDto;
import it.aulab.progetto_blog.models.Post;


public interface PostService {

    List<PostDto> readAll();
    PostDto read (long id);
    PostDto create (Post post);
    PostDto update (long id, Post post);
    void delete (long id);

}
