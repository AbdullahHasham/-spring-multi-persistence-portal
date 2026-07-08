package be.kdg.programming3.project.Repository.springDataRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Magazine;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("springdata")
public interface ArticleSDRepository extends JpaRepository<Article, Integer> {
Article findByTitleIgnoreCase(String title);
    // Finds all articles associated with a specific author ID
    @Query("SELECT a FROM Article a " +
            "JOIN FETCH a.magazine " +
            "JOIN FETCH a.authors au " +
            "WHERE au.id = :authorId")
    List<Article> findAllArticlesByAuthor(@Param("authorId") int authorId);

    Article findById(int id);
    List<Article> findByMagazine_Id(int magazineId);
}
