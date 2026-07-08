package be.kdg.programming3.project.Domain;


import jakarta.persistence.*;

import java.awt.print.Book;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="AUTHOR")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    private LocalDate dateOfBirth;
    private String nationality;

    @ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
    private List<Article> articles;  // Many-to-many relationship


    public Author( String name,Gender gender, LocalDate dateOfBirth, String nationality) {

        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.articles = new ArrayList<>();
    }

    public Author(int id, String name, Gender gender, LocalDate dateOfBirth, String nationality) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.articles = new ArrayList<>();

    }

    public Author() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public List<Article> getArticles() {
        return articles;
    }
    public int getage(){
        return Period.between(dateOfBirth, LocalDate.now()).getYears();

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }


public void addArticle(Article article) {
    this.articles.add(article);
    if (!article.getAuthors().contains(this)) {
        article.addAuthor(this); // Ensure bidirectional consistency
    }}

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", dateOfBirth=" + dateOfBirth +
                ", nationality='" + nationality + '\'' +
                '}';
    }

}
