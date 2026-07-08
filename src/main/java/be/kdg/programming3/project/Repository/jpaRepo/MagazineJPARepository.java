package be.kdg.programming3.project.Repository.jpaRepo;

import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.MagazineRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Repository
@Profile("jpa")
public class MagazineJPARepository implements MagazineRepository {
    @PersistenceContext
    private EntityManager em;
    private static final Logger logger = LoggerFactory.getLogger(MagazineJPARepository.class);


    @Override
    public List<Magazine> showAllMagazines() {
        logger.info("showAllMagazines");
        return  em.createQuery("SELECT m FROM Magazine m order by id", Magazine.class)
                .getResultList();
    }

    @Override
    @Transactional
    public Magazine addMagazine(Magazine magazine) {
        if (!em.contains(magazine)) {
            magazine = em.merge(magazine);
        }
        return magazine;
    }

    @Override
    @Transactional
    public void removeMagazine(int id) {
        Magazine magazine = em.find(Magazine.class, id);
        if (magazine == null) {
            throw new IllegalArgumentException("Magazine with ID " + id + " does not exist.");
        }
        magazine.getArticles().forEach(article -> {
            article.getAuthors().clear();
            em.remove(article);
        });
        magazine.getArticles().clear();
        em.remove(magazine);
    }


    @Override
    @Transactional
    public void updateMagazine(Magazine magazine) {
        if (!em.contains(magazine)) {
            System.out.println("DETACHED MAGAZINE!");
            magazine = em.merge(magazine);
        }
        em.merge(magazine);
    }

    @Override
    public Magazine findMagazineById(int id) {
        return em.find(Magazine.class, id);    }
}
