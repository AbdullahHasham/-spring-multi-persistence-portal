package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Gender;

import java.time.LocalDate;
import java.util.List;

public interface AuthorService {
    List<Author> getAllAuthors();
    void addAuthor(Author author);
    void removeAuthor(int id);
    Author findAuthorById(int id);
    void updateAuthor (Author author);}
