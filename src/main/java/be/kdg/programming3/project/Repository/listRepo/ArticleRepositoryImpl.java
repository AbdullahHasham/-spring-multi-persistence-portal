package be.kdg.programming3.project.Repository.listRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.ArticleRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@Profile("list")
public class ArticleRepositoryImpl implements ArticleRepository {

    private List<Article> articles = new ArrayList<>();

    @Override
    public List<Article> getAllArticles() {
        return articles;
    }

    @Override
    public Article addArticle(Article article) {
        int id = articles.isEmpty() ? 1 : articles.get(articles.size() - 1).getId() + 1;
        article.setId(id);
        articles.add(article);
        return article;
    }
    @Override
    public void removeArticle(int id) {
        //articles.remove(id);
        Article articleToRemove = findArticleById(id);
        if (articleToRemove.getAuthors() != null) { // Add null check
            for (Author author : articleToRemove.getAuthors()) {
                if (author.getArticles() != null) {
                    author.getArticles().remove(articleToRemove);
                }
            }
        }
        articles.remove(articleToRemove);
    }
    @Override
    public Article findArticleById(int id) {
        return articles.stream()
                .filter(article -> article.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Article not found"));
    }

    @Override
    public
    void updateArticle(Article article) {
    }

    @Override
    public List<Article> findAllArticlesByMagazine(int magazineId) {
        return articles.stream().filter(article -> article.getMagazine().getId() == magazineId).collect(Collectors.toList());
    }

    @Override
    public List<Article> findAllArticlesByAuthor(int authorId) {
        return articles.stream().filter(article -> article.getAuthors().stream().anyMatch(author -> author.getId() == authorId)).collect(Collectors.toList());
    }

    @Override
    public Article findArticleByTitle(String title) {
        return articles.stream().filter(article -> article.getTitle()
                .equalsIgnoreCase(title)).findFirst().orElse(null);
    }

}
