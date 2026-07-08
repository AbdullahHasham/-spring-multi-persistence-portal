package be.kdg.programming3.project.Repository.listRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Repository.AuthorRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("list")
public class AuthorRepositoryImpl implements AuthorRepository {
    private Author author;
    private List<Author> authors = new ArrayList<>();

    @Override
    public List<Author> showAllAuthors() {
        return authors;
    }

    @Override
    public Author addAuthor(Author author) {
        int id = authors.isEmpty() ? 1 : authors.get(authors.size() - 1).getId() + 1;
        author.setId(id);
        authors.add(author);
        return author;
    }

    @Override
    public void removeAuthor(int id) {
        Author authorToRemove = findAuthorById(id);
        if (authorToRemove.getArticles() != null && !authorToRemove.getArticles().isEmpty()) {
            for (Article article : authorToRemove.getArticles()) {
                article.getAuthors().remove(authorToRemove);
            }
        }
        authors.remove(authorToRemove);// Remove the author from the repository

    }
    @Override
    public void updateAuthor(Author author) {
    }

    @Override
    public Author findAuthorById(int id) {
        return authors.stream()
                .filter(author -> author.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }
}
