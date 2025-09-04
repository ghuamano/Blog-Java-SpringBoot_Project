package it.aulab.progetto_blog.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "firstname", nullable = true) // changed from "name" to "firstname" solo per chiarezza.
    private String name; // se usi lo stesso nome della colonna, non serve usare @Column, vedere caso
                         // email

    @Column(name = "lastname", nullable = true) // changed from "surname" to "lastname" solo per chiarezza.
    private String surname;

    @Column(nullable = false, unique = true)
    private String email;

    // solo OneToMany y ManyToMany tienen atributo mappedBy en las paréntesis.
    @OneToMany(mappedBy = "author") // mappedBy indica que la relación está mapeada por la propiedad "author" en la
                                    // clase Post. Esto significa que la clase Post tiene una propiedad llamada
                                    // "author" que es de tipo Author.
    @JsonIgnoreProperties("author") // Evita la recursividad infinita al serializar la relación entre Author y Post.
                                    // Cuando se serializa un Author, no se incluirá el campo "author" de Post.
    private List<Post> posts = new ArrayList<Post>(); // se mapea de una lista de tipo Post, cada post sera relacionado
                                                      // a un autor. Se inizia con una lista vacia, asi , si no hay
                                                      // post, no da error (null).

    public Author() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

}
