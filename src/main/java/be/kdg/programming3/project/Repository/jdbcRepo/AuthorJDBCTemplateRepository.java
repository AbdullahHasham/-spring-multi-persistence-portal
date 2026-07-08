package be.kdg.programming3.project.Repository.jdbcRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Gender;
import be.kdg.programming3.project.Repository.AuthorRepository;
import be.kdg.programming3.project.exceptions.DatabaseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.beans.Transient;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
@Repository
@Profile("jdbc")
public class AuthorJDBCTemplateRepository implements AuthorRepository {

    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert insertAuthor;
    private final Logger logger= LoggerFactory.getLogger(AuthorJDBCTemplateRepository.class);


    public AuthorJDBCTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.insertAuthor = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("author")
                .usingGeneratedKeyColumns("id");
    }
    public static Author mapAuthorRow(ResultSet rs, int rowNum) throws SQLException {
        return new Author(rs.getInt("ID"),
                rs.getString("NAME"),
                Gender.valueOf( rs.getString("GENDER")),
                rs.getDate("DATE_OF_BIRTH").toLocalDate(),
                rs.getString("Nationality"));
    }


    @Override
    public List<Author> showAllAuthors() {
        try {
            List<Author> authors = jdbcTemplate.query("SELECT * FROM AUTHOR",
                    AuthorJDBCTemplateRepository::mapAuthorRow);
            authors.forEach(this::loadArticlesForAuthor); // Load associated articles for each author
            return authors;
        } catch (DataAccessException e) {
            logger.error("Error fetching all authors: {}", e.getMessage(), e);
            throw new DatabaseException("Problem finding all authors", e);
        }
    }
    // Load articles associated with an author
    private void loadArticlesForAuthor(Author author) {
        try {
            List<Article> articles = jdbcTemplate.query(
                    "SELECT A.* FROM ARTICLE A " +
                            "JOIN ARTICLE_AUTHOR AA ON A.ID = AA.ARTICLE_ID " +
                            "WHERE AA.AUTHOR_ID = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow,author.getId()

            );
            ArticlesJDBCTemplateRepository articlesJDBCTemplateRepository=new ArticlesJDBCTemplateRepository(jdbcTemplate);
            articles.forEach(articlesJDBCTemplateRepository::loadMagazineForArticle);
            author.setArticles(articles); // Set articles for the author
        } catch (DataAccessException e) {
            logger.error("Error loading articles for author with ID {}: {}", author.getId(), e.getMessage(), e);
        }
    }
    @Override
    public Author findAuthorById(int id) {
        try {
            Author author=jdbcTemplate.queryForObject(
                    "SELECT * FROM author WHERE id = ?",
                    AuthorJDBCTemplateRepository::mapAuthorRow, id);
            if (author!=null){
                loadArticlesForAuthor(author);
            }
            return author;
        } catch (DataAccessException e) {
            logger.warn("Author with ID: {} not found", id);
            return null; // Return null if author is not found
        }
    }
    @Override
    public Author addAuthor(Author author) {
      try   {  int generatedID=insertAuthor.executeAndReturnKey(Map.of(
                "Name",author.getName(),
              "Gender", author.getGender().name(),  // Explicit conversion to string,
                "DATE_OF_BIRTH",author.getDateOfBirth(),
                "Nationality",author.getNationality()
        )).intValue();
        author.setId(generatedID);
        associateAuthorWithArticles(author);
        return author;
      }catch (DataAccessException e){
          logger.error(e.getMessage());
          throw new DatabaseException("Problem adding author", e);
      }
    }
    // Associate articles with the author
    private void associateAuthorWithArticles(Author author) {
        try {
            author.getArticles().forEach(article ->
                    jdbcTemplate.update("INSERT INTO  Article_Author ( ARTICLE_ID,AUTHOR_ID) VALUES (?, ?)",
                            author.getId(), article.getId()));
        } catch (DataAccessException e) {
            logger.error("Error associating articles with author ID {}: {}", author.getId(), e.getMessage(), e);
            throw new RuntimeException("Failed to associate articles with author", e);
        }
    }
    @Override
    public void updateAuthor(Author author) {
       try{
           jdbcTemplate.update("update author SET name=?,Gender=?,DATE_OF_BIRTH=?,Nationality=? WHERE ID=?",
                   author.getName(),
                   author.getGender().name(),  // Explicit conversion to string
                   author.getDateOfBirth(),
                   author.getNationality(),
                   author.getId());
          jdbcTemplate.update("DELETE FROM Article_Author WHERE AUTHOR_ID = ?", author.getId());
           associateAuthorWithArticles(author);

    }
    catch (DataAccessException e) {
       logger.error(e.getMessage());
       throw new DatabaseException("Problem updating author", e);}
    }
    @Override
    @Transactional
    public void removeAuthor(int id) {
        try {
            jdbcTemplate.update("DELETE FROM Article_Author WHERE AUTHOR_ID = ?", id);
            jdbcTemplate.update("delete from author where id=?", id);
        } catch (DataAccessException e) {
            logger.error("Error removing author with ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Failed to remove author", e);
        }
    }


}
