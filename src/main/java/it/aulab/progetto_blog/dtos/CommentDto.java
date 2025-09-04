package it.aulab.progetto_blog.dtos;


public class CommentDto {

    private long id;
    private String email;
    private String body;
    private String date;
    
    private PostDto post;
    
    
    public CommentDto() {
    }


    public long getId() {
        return id;
    }


    public void setId(long id) {
        this.id = id;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getBody() {
        return body;
    }


    public void setBody(String body) {
        this.body = body;
    }


    public String getDate() {
        return date;
    }


    public void setDate(String date) {
        this.date = date;
    }


    public PostDto getPost() {
        return post;
    }


    public void setPost(PostDto post) {
        this.post = post;
    }

}
