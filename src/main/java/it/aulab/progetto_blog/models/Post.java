package it.aulab.progetto_blog.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    @Column(nullable = false, length = 100)
    private String title; //aquí no es necesario el @Column(name= "title") porque el nombre de la variable es igual al nombre de la columna del DB

    @Column(nullable = false, length = 100)
    private String body;//aquí no es necesario el @Column(name= "title") porque el nombre de la variable es igual al nombre de la columna del DB

    @Column(length = 8)
    private String publishDate;//Esta escrita en camelCase, pero en la base de datos está en snake_case. Spring lo convierte en Snake_case automáticamente, por lo que no es necesario el @Column(name= "publish_date") aquí. Si lo pones, no pasa nada, pero no es necesario.

    //Foreign key
    @ManyToOne
    @JoinColumn(name = "author_id") // nuestra columna autor_id en la tabla posts, que es la clave foránea que hace referencia a la tabla authors.digo que el punto de anclaje con author.
    @JsonIgnoreProperties("posts")
    private Author author; // Relación con la clase Author, no es necesario el @Column(name= "author") aquí porque no es una columna de la tabla, sino una relación con otra tabla. Si lo pones, no pasa nada, pero no es necesario.

    //No es una Foreign key
    //solo OneToMany y ManyToMany tienen atributo en las paréntesis.
    @OneToMany(mappedBy = "post")// mappedBy indica que la relación está mapeada por la propiedad "post" en la clase Comment. Esto significa que la clase Comment tiene una propiedad llamada "post" que es de tipo Post.
    @JsonIgnoreProperties("post") // Evita la recursividad infinita al serializar la relación entre Post y Comment. Cuando se serializa un Post, no se incluirá el campo "post" de Comment.
    private List<Comment> comments = new ArrayList<Comment>(); // Relación con la clase Comment, todos los comments estarán dentro de una lista (con objetos de tipo comment).

    public Post() {
    } // Constructor vacío para JPA (Clases de tipo POJO)
    

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }


    public Author getAuthor() {
        return author;
    }


    public void setAuthor(Author author) {
        this.author = author;
    }


    public List<Comment> getComments() {
        return comments;
    }


    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }
    
}
