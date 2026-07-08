package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
@Profile({"list","jdbc","jpa"})
@Service
public class ArticleServiceImpl implements ArticleService {
   ArticleRepository articleRepository;

   @Autowired
   public ArticleServiceImpl(ArticleRepository articleRepository) {
       this.articleRepository = articleRepository;
   }

    @Override
    public List<Article> getAllArticles() {
        return articleRepository.getAllArticles();
    }

    @Override
    public Article addArticle(Article article) {
        return articleRepository.addArticle(article);

    }

    @Override
    public void removeArticle(int id ) {
        articleRepository.removeArticle(id);

    }

    @Override
    public Article findArticleById(int id) {
        return  articleRepository.findArticleById(id);
    }

    @Override
    public void updateArticle(Article article) {
       articleRepository.updateArticle(article);
    }

    @Override
    public List<Article> findAllArticlesByMagazine(int magazineId) {
        return articleRepository.findAllArticlesByMagazine(magazineId);
    }

    @Override
    public List<Article> findAllArticlesByAuthor(int authorId) {
        return articleRepository.findAllArticlesByAuthor(authorId);
    }

    @Override
    public Article findArticleByTitle(String title) {
        return articleRepository.findArticleByTitle(title);
    }
}
