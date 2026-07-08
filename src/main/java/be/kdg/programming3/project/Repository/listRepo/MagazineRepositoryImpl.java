package be.kdg.programming3.project.Repository.listRepo;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.MagazineRepository;
import be.kdg.programming3.project.Service.ArticleService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Profile("list")
@Repository
public class MagazineRepositoryImpl implements MagazineRepository {

    private List<Magazine> magazines=new ArrayList<Magazine>();
    private ArticleService articleService;
    public MagazineRepositoryImpl(ArticleService articleService) {
        this.articleService = articleService;
    }
    @Override
    public List<Magazine> showAllMagazines() {
        return magazines;
    }

    @Override
    public Magazine addMagazine(Magazine magazine) {
        int id = magazines.isEmpty() ? 1 : magazines.get(magazines.size() - 1).getId() + 1;
        magazine.setId(id);
       magazines.add(magazine);
       return magazine;
    }
    @Override
    public void removeMagazine(int id) {
//        Magazine magazine = findMagazineById(id);
//        for (Article article : magazine.getArticles()) {
//            if (article.getAuthors() != null) {
//                article.getAuthors().forEach(author -> author.getArticles().remove(article));
//            }
//        }
//        magazine.getArticles().clear();
//        magazines.remove(magazine);

        Magazine magazine = findMagazineById(id);
        magazine.getArticles().forEach(a -> a.getAuthors().forEach(au -> au.getArticles().remove(a)));
        magazine.getArticles().stream().toList().forEach(a -> articleService.removeArticle(a.getId()));
        magazines.remove(magazine);

    }

    @Override
    public void updateMagazine(Magazine magazine) {}

    @Override
    public Magazine findMagazineById(int id) {
        return magazines.stream()
                .filter(magazine -> magazine.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Magazine with ID " + id + " not found"));
    }

}
