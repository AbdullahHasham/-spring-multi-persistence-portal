package be.kdg.programming3.project.Service.springData;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.MagazineRepository;
import be.kdg.programming3.project.Repository.springDataRepo.ArticleSDRepository;
import be.kdg.programming3.project.Repository.springDataRepo.MagazineSDRepository;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.MagazineService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@Profile("springdata")

public class MagazineSDServiceImpl implements MagazineService {
    private final MagazineSDRepository magazineSDRepository;
    private final ArticleSDRepository articleSDRepository;
    private final ArticleService articleService;

    public MagazineSDServiceImpl(MagazineSDRepository magazineSDRepository, ArticleSDRepository articleSDRepository, ArticleService articleService) {
        this.magazineSDRepository = magazineSDRepository;
        this.articleSDRepository = articleSDRepository;
        this.articleService = articleService;
    }

    @Override
    public List<Magazine> showAllMagazines() {
        return magazineSDRepository.findAll();
    }

    @Override
    public Magazine addMagazine(Magazine magazine) {
        return magazineSDRepository.save(magazine);
    }

    @Override
    public void removeMagazine(int id) {
        Magazine magazine = findMagazineById(id);
        magazine.getArticles().forEach(article -> {
            article.getAuthors().forEach(author -> author.getArticles().remove(article)); // Clear from authors
            article.getAuthors().clear();
        });
        magazine.getArticles().forEach(articleService::updateArticle);
        magazine.getArticles().clear();
        magazineSDRepository.deleteById(id);
    }

    @Override
    public void updateMagazine(Magazine magazine) {
        magazineSDRepository.save(magazine);
    }

    @Override
    public Magazine findMagazineById(int id) {
        return magazineSDRepository.findById(id);
    }
}
