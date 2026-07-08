package be.kdg.programming3.project.Repository;

import be.kdg.programming3.project.Domain.Author;

import java.util.List;

public interface AuthorRepository {
    List<Author> showAllAuthors();
    Author addAuthor(Author author );
    void removeAuthor(int id );
    void updateAuthor(Author author);
    Author findAuthorById(int id);
}
