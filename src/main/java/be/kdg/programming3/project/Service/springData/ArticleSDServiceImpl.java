package be.kdg.programming3.project.Service.springData;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Repository.ArticleRepository;
import be.kdg.programming3.project.Repository.springDataRepo.ArticleSDRepository;
import be.kdg.programming3.project.Service.ArticleService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@Profile("springdata")

public class ArticleSDServiceImpl implements ArticleService {

    private final ArticleSDRepository articleSDRepository;

    public ArticleSDServiceImpl( ArticleSDRepository articleSDRepository) {
        this.articleSDRepository = articleSDRepository;
    }

    @Override
    public List<Article> getAllArticles() {
        return articleSDRepository.findAll();
    }

    @Override
    public Article addArticle(Article article) {
        return articleSDRepository.save(article);
    }

    @Override
    public void removeArticle(int id) {
        Article article = findArticleById(id);
        if (article == null) {
            throw new IllegalArgumentException("Article with ID " + id + " does not exist.");
        }
        article.getAuthors().forEach(author -> author.getArticles().remove(article));
        article.getAuthors().clear();
        if (article.getMagazine() != null) {
            article.getMagazine().getArticles().remove(article);
        }
       articleSDRepository.deleteById(id);
    }

    @Override
    public Article findArticleById(int id) {
        return articleSDRepository.findById(id);
    }

    @Override
    public void updateArticle(Article article) {
        articleSDRepository.save(article);
    }

    @Override
    public List<Article> findAllArticlesByMagazine(int magazineId) {
        return articleSDRepository.findByMagazine_Id(magazineId);
    }

    @Override
    public List<Article> findAllArticlesByAuthor(int authorId) {
        return articleSDRepository.findAllArticlesByAuthor(authorId);
    }

    @Override
    public Article findArticleByTitle(String title) {
        return articleSDRepository.findByTitleIgnoreCase(title);
    }
}
