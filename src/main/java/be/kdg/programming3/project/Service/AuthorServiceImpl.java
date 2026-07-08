package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
@Profile({"list","jdbc","jpa"})
@Service
public class AuthorServiceImpl implements AuthorService {
    AuthorRepository authorRepository;

    @Autowired
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }
    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.showAllAuthors();
    }

    @Override
    public void addAuthor(Author author) {
        authorRepository.addAuthor(author);
    }

    @Override
    public void removeAuthor(int id) {
        authorRepository.removeAuthor(id);
    }

    @Override
    public Author findAuthorById(int id) {
        return  authorRepository.findAuthorById(id);

    }

    @Override
    public void updateAuthor(Author author) {
        authorRepository.updateAuthor(author);

    }

}

