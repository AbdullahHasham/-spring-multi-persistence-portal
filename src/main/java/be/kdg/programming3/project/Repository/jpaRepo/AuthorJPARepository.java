package be.kdg.programming3.project.Repository.jpaRepo;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Repository.AuthorRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Repository
@Profile("jpa")
public class AuthorJPARepository implements AuthorRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Author> showAllAuthors() {
        return em.createQuery("select a from Author a", Author.class).getResultList();
    }

    @Override
    @Transactional
    public Author addAuthor(Author author) {
        if (!em.contains(author)) {
            System.out.println("DETACHED AUTHOR!");
            author = em.merge(author);
        }
        em.persist(author);
        return author;
    }

    @Override
    @Transactional
    public void removeAuthor(int id) {
        Author author = em.find(Author.class, id);
        if (author == null) {
            throw new IllegalArgumentException("Author with ID " + id + " does not exist.");
        }
        author.getArticles().forEach(article -> article.getAuthors().remove(author));
        em.remove(author);
    }

    @Override
    @Transactional
    public void updateAuthor(Author author) {
        if (!em.contains(author)) {
            System.out.println("DETACHED AUTHOR!");
            author = em.merge(author);
        }
        em.merge(author);
    }

    @Override
    public Author findAuthorById(int id) {
        return em.find(Author.class, id);
    }
}
