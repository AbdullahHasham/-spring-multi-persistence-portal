package be.kdg.programming3.project.Repository.jpaRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Repository.ArticleRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Repository
@Profile("jpa")

public class ArticleJPARepository implements ArticleRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Article> getAllArticles() {
        TypedQuery<Article> query = em.createQuery("SELECT a FROM Article a", Article.class);
        return query.getResultList();    }
    @Override
    @Transactional
    public Article addArticle(Article article) {
        if (!em.contains(article)) {
            System.out.println("DETACHED ARTICLE!");
            article = em.merge(article);
        }
        em.persist(article);
        return article;
    }
    @Override
    @Transactional
    public void removeArticle(int id) {
        Article article = em.find(Article.class, id);
        if (article == null) {
            throw new IllegalArgumentException("Article with ID " + id + " does not exist.");
        }
        // Clear authors associated with the article
        article.getAuthors().clear();
        em.remove(article);

    }
    @Override
    public Article findArticleById(int id) {
        return em.find(Article.class, id);
    }

    @Override
    @Transactional
    public void updateArticle(Article article) {
        if (!em.contains(article)) {
            System.out.println("DETACHED ARTICLE!");
            article = em.merge(article);
        }
        em.merge(article);
    }

    @Override
    public List<Article> findAllArticlesByMagazine(int magazineId) {
        return em.createQuery(
                "SELECT a FROM Article a WHERE a.magazine.id = :magazineId",
                Article.class)
                .setParameter("magazineId", magazineId)
                .getResultList();
    }

    @Override
    public List<Article> findAllArticlesByAuthor(int authorId) {
        return em.createQuery(
                "SELECT a FROM Article a JOIN a.authors auth WHERE auth.id = :authorId",
                Article.class).
                setParameter("authorId", authorId)
                .getResultList();
    }

    @Override
    public Article findArticleByTitle(String title) {
//        return em.find(Article.class, title);
        try {
            // JPQL query to find an article by its title
            return em.createQuery("SELECT a FROM Article a WHERE a.title = :title", Article.class)
                    .setParameter("title", title)
                    .getSingleResult(); // Returns the result if one is found
        } catch (Exception e) {
            return null;
        }

    }
}
