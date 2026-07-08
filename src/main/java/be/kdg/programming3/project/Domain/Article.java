package be.kdg.programming3.project.Domain;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ARTICLE")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private int wordCount;
    @ManyToOne(fetch = FetchType.EAGER) // Eagerly load the magazine
    @JoinColumn(name = "MAGAZINE_ID", nullable = false)
    private Magazine magazine;  // One-to-many relationship
    @ManyToMany(fetch = FetchType.EAGER) // Eagerly load the authors
    @JoinTable(
            name = "ARTICLE_AUTHOR",
            joinColumns = @JoinColumn(name = "ARTICLE_ID"),
            inverseJoinColumns = @JoinColumn(name = "AUTHOR_ID")
    )
    private List<Author> authors;  // Many-to-many relationship

    // needed by JPA
    public Article() {

    }

    public Article(int id,String title, int wordCount, Magazine magazine) {
        this.id=id;
        this.title = title;
        this.wordCount = wordCount;
        this.magazine = magazine;
        this.authors = new ArrayList<>();
        if (this.magazine != null){
        this.magazine.addArticle(this);}
    }
    //created for easy usage in jdbc repository
    public Article(int id, String title, int wordCount) {
        this.id = id;
        this.title = title;
        this.wordCount = wordCount;
        this.authors = new ArrayList<>();
    }

    public Article( String title, int wordCount) {
        this.title = title;
        this.wordCount = wordCount;
        this.authors = new ArrayList<>();
    }

    public Article(String title, Integer wordCount, Magazine magazine) {
        this.title = title;
        this.wordCount = wordCount;
        this.authors = new ArrayList<>();
        this.magazine = magazine;
    }

    public Article(int id, String title, int wordCount, int magazineId) {

    }


    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public void setMagazine(Magazine magazine) {
        this.magazine = magazine;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public String getTitle() {
        return title;
    }

    public int getWordCount() {
        return wordCount;
    }

    public Magazine getMagazine() {
        return magazine;
    }

    public List<Author> getAuthors() {
        return authors;
    }


public void addAuthor(Author author) {
    authors.add(author);
    if (!author.getArticles().contains(this)) {
        author.addArticle(this); // Ensure bidirectional consistency
    }

}

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", wordCount=" + wordCount +
                ", magazine=" + (magazine != null ? magazine.getName() : "None") +
                ", authors=" + authors.stream().map(Author::getName).toList()+
                '}';
    }

}
