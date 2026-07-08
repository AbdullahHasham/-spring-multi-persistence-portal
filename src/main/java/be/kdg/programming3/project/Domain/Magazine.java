package be.kdg.programming3.project.Domain;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;


@Entity
@Table(name = "MAGAZINE")
public class Magazine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Genre genre;  // Enum

    @Column(name = "PUBLISH_DATE", nullable = false)
    private LocalDate publishDate;

    @OneToMany(mappedBy = "magazine", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Article> articles;  // One-to-many relationship

    public Magazine() {
    }
    public Magazine(int id,String name, Genre genre, LocalDate publishDate) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.publishDate = publishDate;
        this.articles = new ArrayList<>();
    }
    public Magazine( String name, Genre genre, LocalDate publishDate) {
        this.name = name;
        this.genre = genre;
        this.publishDate = publishDate;
        this.articles = new ArrayList<>();//added to check to update the magazine
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }

    public String getName() {
        return name;
    }

    public Genre getGenre() {
        return genre;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public List<Article> getArticles() {
        return articles;
    }

    public void addArticle(Article article) {
        if (!articles.contains(article)) {
            articles.add(article);
            article.setMagazine(this); // Ensure bidirectional consistency
        }
    }

    @Override
    public String toString() {
        return "Magazine ID: " + id +
                ", Name: " + name +
                ", Genre: " + genre +
                ", Publish Date: " + publishDate +
                ", articles=" + articles.stream().map(Article::getTitle).toList() +
                '}';
//                ", Articles Count: " + (articles != null ? articles.size() : 0);
    }

}
