package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;

import java.util.List;

public interface ArticleService {

    List<Article> getAllArticles();
    Article addArticle(Article article);
    void removeArticle(int id);
    Article findArticleById(int id);
    void updateArticle (Article article);
    // New methods
    List<Article> findAllArticlesByMagazine(int magazineId);
    List<Article> findAllArticlesByAuthor(int authorId);
    Article findArticleByTitle(String title);


}
