package be.kdg.programming3.project.Repository;

import be.kdg.programming3.project.Domain.Article;

import java.util.List;

public interface ArticleRepository {
    List<Article> getAllArticles();
    Article addArticle(Article article);
    void removeArticle( int id);
    Article findArticleById(int id);
    void updateArticle (Article article);
    // New methods to be added
    List<Article> findAllArticlesByMagazine(int magazineId);
    List<Article> findAllArticlesByAuthor(int authorId);
    Article findArticleByTitle(String title);


}
