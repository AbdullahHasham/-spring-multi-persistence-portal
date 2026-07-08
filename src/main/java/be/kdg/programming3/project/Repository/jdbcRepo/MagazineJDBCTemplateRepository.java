package be.kdg.programming3.project.Repository.jdbcRepo;
import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.MagazineRepository;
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

@Profile("jdbc")
@Repository
public class MagazineJDBCTemplateRepository implements MagazineRepository {
    private final Logger logger= LoggerFactory.getLogger(MagazineJDBCTemplateRepository.class);
    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert insertMagazine;

    public MagazineJDBCTemplateRepository(JdbcTemplate  jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
        insertMagazine= new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("MAGAZINE").usingGeneratedKeyColumns("id");
    }

    //Create a method that maps a resultset record to a domain object
    public static Magazine MagazinemapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Magazine(rs.getInt("ID"),
                rs.getString("NAME"),
                Genre.valueOf(rs.getString("GENRE")),
                rs.getDate("PUBLISH_DATE").toLocalDate());

    }


    @Override
    public List<Magazine> showAllMagazines() {
        try {
            List<Magazine> magazines = jdbcTemplate.query("SELECT * FROM MAGAZINE",
                                                            MagazineJDBCTemplateRepository::MagazinemapRow);
            magazines.forEach(this::loadArticlesForMagazine);//loading articles for the magazine
            if (magazines.isEmpty()) {
                logger.warn("No magazines found in the database.");
            }
            return magazines;
        }
        catch(Exception e){
            logger.error(e.getMessage());
            throw new DatabaseException("Problems finidng all the magazine");
        }
    }

    // Load articles associated with a magazine
    private void loadArticlesForMagazine(Magazine magazine) {
        try {
            // Query to fetch articles associated with the magazine
            List<Article> articles = jdbcTemplate.query(
                    "SELECT * FROM ARTICLE WHERE MAGAZINE_ID = ?",
                    ArticlesJDBCTemplateRepository::mapArticleRow,
                    magazine.getId()
            );

            // Load magazines for each article
            ArticlesJDBCTemplateRepository articlesJDBCTemplateRepository = new ArticlesJDBCTemplateRepository(jdbcTemplate);
            articles.forEach(articlesJDBCTemplateRepository::loadMagazineForArticle);
            // Set the articles to the magazine
            magazine.setArticles(articles);
        } catch (DatabaseException e) {
            logger.error("Error loading articles for magazine with ID {}: {}", magazine.getId(), e.getMessage(), e);
            throw new DatabaseException("Problem loading articles for magazine with ID " + magazine.getId());
        }
    }

    @Override
    public Magazine addMagazine(Magazine magazine) {
        try {
            Number generatedId = insertMagazine.executeAndReturnKey(Map.of(
                    "NAME", magazine.getName(),
                    "GENRE", magazine.getGenre().toString(),
                    "PUBLISH_DATE", (magazine.getPublishDate())
            )).intValue();
            magazine.setId(generatedId.intValue());
            logger.info("Magazine added with ID: {}", generatedId);
            return magazine;
        } catch (DatabaseException e) {
            logger.error("Failed to add magazine: {}", magazine, e);
            throw new DatabaseException("Problem adding magazine to the database.");
        }
    }
    @Override
    @Transactional
    public void removeMagazine(int id) {
        try {
            int removedAssociations = jdbcTemplate.update(
                    "DELETE FROM Article_Author WHERE ARTICLE_ID IN " +
                            "(SELECT ID FROM ARTICLE WHERE MAGAZINE_ID = ?)", id
            );
            logger.info("Removed {} associations from Article_Author for magazine ID: {}", removedAssociations, id);
            int removedArticles = jdbcTemplate.update(
                    "DELETE FROM ARTICLE WHERE MAGAZINE_ID = ?", id
            );
            logger.info("Removed {} articles associated with magazine ID: {}", removedArticles, id);
            int removedMagazines = jdbcTemplate.update(
                    "DELETE FROM MAGAZINE WHERE ID = ?", id
            );
            if (removedMagazines == 0) {
                logger.warn("No magazine found with ID: {}", id);
                throw new DatabaseException("No magazine found with ID " + id);
            }
            logger.info("Magazine with ID {} was successfully removed.", id);
        } catch (DatabaseException e) {
            logger.error("Error removing magazine with ID {}: {}", id, e.getMessage(), e);
            throw new DatabaseException("Problem removing magazine with ID " + id);
        }
    }
    @Override
    public void updateMagazine(Magazine magazine) {
            try {
                // Step 1: Update the magazine's basic details
                int updatedRows = jdbcTemplate.update(
                        "UPDATE MAGAZINE SET NAME = ?, GENRE = ?, PUBLISH_DATE = ? WHERE ID = ?",
                        magazine.getName(),
                        magazine.getGenre().toString(),
                        java.sql.Date.valueOf(magazine.getPublishDate()),
                        magazine.getId()
                );

                if (updatedRows == 0) {
                    logger.warn("No magazine found to update with ID: {}", magazine.getId());
                    throw new DatabaseException("No magazine found to update with ID " + magazine.getId());
                }

                logger.info("Magazine with ID {} was updated.", magazine.getId());

                // Step 2: Re-associate articles with the updated magazine
                if (magazine.getArticles() != null && !magazine.getArticles().isEmpty()) {
                    for (Article article : magazine.getArticles()) {
                        jdbcTemplate.update(
                                "UPDATE ARTICLE SET MAGAZINE_ID = ? WHERE ID = ?",
                                magazine.getId(),
                                article.getId()
                        );
                        logger.info("Article ID {} re-associated with magazine ID {}", article.getId(), magazine.getId());
                    }
                } else {
                    logger.warn("No articles provided for reassociation with magazine ID {}", magazine.getId());
                }

            } catch (DataAccessException e) {
                logger.error("Error updating magazine with ID {}: {}", magazine.getId(), e.getMessage(), e);
                throw new DatabaseException("Problem updating magazine with ID " + magazine.getId(), e);
            }
        }

    @Override
    public Magazine findMagazineById(int id) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM MAGAZINE WHERE ID = ?",
                    MagazineJDBCTemplateRepository::MagazinemapRow, id
            );
        } catch (Exception e) {
            logger.error("Failed to find magazine with ID: {}", id, e);
            throw new DatabaseException("Problem finding magazine with ID " );
        }
    }
}
