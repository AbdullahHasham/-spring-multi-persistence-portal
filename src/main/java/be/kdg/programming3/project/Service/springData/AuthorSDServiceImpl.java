package be.kdg.programming3.project.Service.springData;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Repository.AuthorRepository;
import be.kdg.programming3.project.Repository.springDataRepo.ArticleSDRepository;
import be.kdg.programming3.project.Repository.springDataRepo.AuthorSDRepository;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.AuthorService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Profile("springdata")

public class AuthorSDServiceImpl implements AuthorService {
    private final AuthorSDRepository authorSDRepository;
    private final ArticleSDRepository articleSDRepository;
    private final ArticleService articleService;

    public AuthorSDServiceImpl(AuthorSDRepository authorSDRepository, ArticleSDRepository articleSDRepository, ArticleService articleService) {
        this.authorSDRepository = authorSDRepository;
        this.articleSDRepository = articleSDRepository;
        this.articleService = articleService;
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorSDRepository.findAll();
    }

    @Override
    public void addAuthor(Author author) {
        authorSDRepository.save(author);
    }

    @Override
    public void removeAuthor(int id) {
        Author author = findAuthorById(id);
        author.getArticles().forEach(article -> article.getAuthors().remove(author));
        author.getArticles().forEach(articleService::updateArticle);
        author.getArticles().clear();
        authorSDRepository.deleteById(id);
    }

    @Override
    public Author findAuthorById(int id) {

        return authorSDRepository.findById(id).get();
    }

    @Override
    public void updateAuthor(Author author) {

        authorSDRepository.save(author);
    }
}
