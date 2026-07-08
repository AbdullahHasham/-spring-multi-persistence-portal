package be.kdg.programming3.project.Repository.jdbcRepo;

import be.kdg.programming3.project.Domain.*;
import be.kdg.programming3.project.Repository.ArticleRepository;
import be.kdg.programming3.project.exceptions.DatabaseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;


@Repository
@Profile("jdbc")
public class ArticlesJDBCTemplateRepository implements ArticleRepository {


    private final Logger logger = LoggerFactory.getLogger(ArticlesJDBCTemplateRepository.class);
    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert insertArticle;

    public ArticlesJDBCTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        insertArticle = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("article")
                .usingGeneratedKeyColumns("id");
    }


    // Helper method: maps the columns of the DB to the attributes of the Article
    public static Article mapArticleRow(ResultSet rs, int rowId) throws SQLException {
        return new Article(rs.getInt("ID"),
                rs.getString("TITLE"),
                rs.getInt("WORD_COUNT"));
               // rs.getInt("MAGAZINE_ID"));  // Magazine ID will be used for loading
    }


    @Override
    public List<Article> getAllArticles() {
        try {
            List<Article> articles = jdbcTemplate.query("SELECT * FROM ARTICLE",
                    ArticlesJDBCTemplateRepository::mapArticleRow);
            articles.forEach(this::loadMagazineForArticle); // Load the magazine for each article
            articles.forEach(this::loadAuthorsForArticle);  // Load authors for each article
            return articles;
        } catch (DatabaseException e) {
            logger.error("Error fetching all articles: {}", e.getMessage(), e);
            return null;  //do nohing
        }
    }
    public void loadAuthorsForArticle(Article article) {
        try {
            // Query to get authors related to this article
            List<Author> authors = jdbcTemplate.query(
                    "SELECT A.* FROM AUTHOR A " +
                            "JOIN ARTICLE_AUTHOR AA ON A.ID = AA.AUTHOR_ID " +
                            "WHERE AA.ARTICLE_ID = ?",
                   AuthorJDBCTemplateRepository::mapAuthorRow,article.getId()
            );
            article.setAuthors(authors);
        } catch (DataAccessException e) {
            logger.error("Error loading authors for article with ID {}: {}", article.getId(), e.getMessage(), e);
        }
    }
    public void loadMagazineForArticle(Article article) {
        try {
            // Query to get the magazine related to this article
            Magazine magazine = jdbcTemplate.queryForObject(
                    "SELECT * FROM MAGAZINE M " +
                            "join Article A on M.ID=A.MAGAZINE_ID" +
                            "  WHERE A.ID = ?",

                   MagazineJDBCTemplateRepository::MagazinemapRow, article.getId()
            );
            article.setMagazine(magazine);
        } catch (DataAccessException e) {
            logger.error("Error loading magazine for article with ID {}: {}", article.getId(), e.getMessage(), e);
        }
    }



    @Override
    public Article addArticle(Article article) {
        int generatedID = insertArticle.executeAndReturnKey(Map.of(
                "TITLE", article.getTitle(),
                "WORD_COUNT", article.getWordCount(),
                "MAGAZINE_ID",article.getMagazine().getId()
        )).intValue();
        article.setId(generatedID);
        return article;
    }
    @Override
    public void updateArticle(Article article) {
        try {
            jdbcTemplate.update("UPDATE article SET title = ?,word_count = ? WHERE id = ?",
                    article.getTitle(),
                    article.getWordCount(),
                    article.getId());
            // Remove old associations between article and authors
           jdbcTemplate.update("DELETE FROM Article_Author WHERE ARTICLE_ID = ?", article.getId());

            // Re-associate the article with authors
            associateArticleWithAuthors(article);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            throw new DatabaseException("Problem updating the article...", e);
        }
    }
    private void associateArticleWithAuthors(Article article) {
        try {

            if (article.getAuthors() != null) {
                for (Author author : article.getAuthors()) {
                    jdbcTemplate.update("INSERT INTO Article_Author (ARTICLE_ID, AUTHOR_ID) VALUES (?, ?)",
                            article.getId(), author.getId());
                }
            }
        } catch (DataAccessException e) {
            logger.error("Error associating article with authors: {}", e.getMessage(), e);
            throw new DatabaseException("Problem associating article with authors", e);
        }
    }


    @Override
    public Article findArticleById(int id) {
        try {
            Article article=jdbcTemplate.queryForObject(
                    "SELECT * FROM article WHERE id = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow, id);
            if (article!=null){
                loadAuthorsForArticle(article);
                loadMagazineForArticle(article);
            }
            return article;
        } catch (DataAccessException e) {
            logger.warn("Author with ID: {} not found", id);
            return null; // Return null if author is not found
        }
    }
    @Override
    public List<Article> findAllArticlesByMagazine(int magazineId) {
        try {
            List<Article> articles = jdbcTemplate.query(
                    "SELECT * FROM ARTICLE WHERE MAGAZINE_ID = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow, magazineId);
            articles.forEach(this::loadMagazineForArticle);  // Load magazine for each article
            articles.forEach(this::loadAuthorsForArticle);  // Load authors for each article
            return articles;
        } catch (DataAccessException e) {
            logger.error("Error fetching articles for magazine with ID {}: {}", magazineId, e.getMessage(), e);
            return null;
        }
    }
    @Override
    public List<Article> findAllArticlesByAuthor(int authorId) {
        try {
            List<Article> articles = jdbcTemplate.query(
                    "SELECT A.* FROM ARTICLE A " +
                            "JOIN ARTICLE_AUTHOR AA ON A.ID = AA.ARTICLE_ID " +
                            "WHERE AA.AUTHOR_ID = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow, authorId);
            articles.forEach(this::loadMagazineForArticle);  // Load magazine for each article
            articles.forEach(this::loadAuthorsForArticle);  // Load authors for each article
            return articles;
        } catch (DataAccessException e) {
            logger.error("Error fetching articles for author with ID {}: {}", authorId, e.getMessage(), e);
            return null;
        }
    }

    @Override
    public Article findArticleByTitle(String title) {

        try {
            Article article = jdbcTemplate.queryForObject(
                    "SELECT A.* FROM ARTICLE A " +
                            "WHERE A.TITLE = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow, title);
            loadMagazineForArticle(article);
            loadAuthorsForArticle(article);
            return article;
        } catch (DataAccessException e) {
            logger.error("Error fetching articles for author with ID {}: {}", title, e.getMessage(), e);
            return null;
        }
    }


    @Override
    @Transactional
    public void removeArticle(int id) {
        try {
            jdbcTemplate.update("DELETE FROM Article_Author WHERE ARTICLE_ID = ?", id);
            jdbcTemplate.update("DELETE FROM article WHERE ID = ?", id);
        } catch (DataAccessException e) {
            logger.error("Error removing article with ID {}: {}", id, e.getMessage(), e);
            throw new DatabaseException("Problem deleting the article", e);
        }
    }

}
