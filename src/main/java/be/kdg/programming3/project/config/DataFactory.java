package be.kdg.programming3.project.config;

import be.kdg.programming3.project.Domain.*;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.AuthorService;
import be.kdg.programming3.project.Service.MagazineService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataFactory {
    private static ArticleService articleService;
    private static AuthorService authorService;
    private static MagazineService magazineService;

    public DataFactory(ArticleService articleService, AuthorService authorService,MagazineService magazineService) {
        this.articleService = articleService;
        this.authorService = authorService;
        this.magazineService = magazineService;
    }
    public static void seed() {

        Magazine techMag = new Magazine(1,"Tech Today", Genre.TECHNOLOGY, LocalDate.of(2024, 1, 15));
        Magazine scienceMag = new Magazine(2,"Science Digest", Genre.SCIENCE, LocalDate.of(2024, 2, 10));
        Magazine literatureMag = new Magazine(3,"Literary World", Genre.LITERATURE, LocalDate.of(2024, 3, 20));
        Magazine newsMag = new Magazine(4,"Global News", Genre.NEWS, LocalDate.of(2024, 4, 5));

        // Creating articles
        Article article1 = new Article(1,"AI Revolution", 2000, techMag);
        Article article2 = new Article(2,"Quantum Computing", 1500, techMag);
        Article article3 = new Article(3,"Space Exploration", 2200, scienceMag);
        Article article4 = new Article(4,"Genetic Engineering", 1700, scienceMag);
        Article article5 = new Article(5,"Postmodernism in Fiction", 1600, literatureMag);
        Article article6 = new Article(6,"Shakespeare in the 21st Century", 1900, literatureMag);
        Article article7 = new Article(7,"Global Economic Shifts", 1800, newsMag);
        Article article8 = new Article(8,"Climate Change Impact", 2000, newsMag);
        Article article9 = new Article(9,"Political Changes in 2024", 1500, newsMag);

        // Creating authors
        Author author1 = new Author(1,"Elon Musk", Gender.MALE, LocalDate.of(1971, 6, 28), "American");
        Author author2 = new Author(2,"Sheryl Sanderberg",Gender.FEMALE, LocalDate.of(1969, 8, 28), "American");
        Author author3 = new Author(3,"Nadella Satya",Gender.MALE, LocalDate.of(1967, 8, 19), "Indian");
        Author author4 = new Author(4,"Neil deGrasse Tyson",Gender.MALE, LocalDate.of(1958, 10, 5), "American");
        Author author5 = new Author(5,"Jane Goodall",Gender.FEMALE, LocalDate.of(1934, 4, 3), "British");
        Author author6 = new Author(6,"Margaret Atwood",Gender.FEMALE, LocalDate.of(1939, 11, 18), "Canadian");
        Author author7 = new Author(7,"Haruki Murakami", Gender.FEMALE,LocalDate.of(1949, 1, 12), "Japanese");
        Author author8 = new Author(8,"Anderson Cooper", Gender.X,LocalDate.of(1967, 6, 3), "American");
        Author author9 = new Author(9,"Christiane Amanpour",Gender.FEMALE, LocalDate.of(1958, 1, 12), "British-Iranian");
        Author author10 = new Author(10,"Fareed Zakaria",Gender.MALE, LocalDate.of(1964, 1, 20), "Indian-American");

        // Add magazines to the repository
        magazineService.showAllMagazines().add(techMag);
        magazineService.showAllMagazines().add(scienceMag);
        magazineService.showAllMagazines().add(literatureMag);
        magazineService.showAllMagazines().add(newsMag);

        // Adding to the lists
        articleService.getAllArticles().add(article1);
        articleService.getAllArticles().add(article2);
        articleService.getAllArticles().add(article3);
        articleService.getAllArticles().add(article4);
        articleService.getAllArticles().add(article5);
        articleService.getAllArticles().add(article6);
        articleService.getAllArticles().add(article7);
        articleService.getAllArticles().add(article8);
        articleService.getAllArticles().add(article9);
       // articleService.getAllArticles().add(article10);

        authorService.getAllAuthors().add(author1);
        authorService.getAllAuthors().add(author2);
        authorService.getAllAuthors().add(author3);
        authorService.getAllAuthors().add(author4);
        authorService.getAllAuthors().add(author5);
        authorService.getAllAuthors().add(author6);
        authorService.getAllAuthors().add(author7);
        authorService.getAllAuthors().add(author8);
        authorService.getAllAuthors().add(author9);
        authorService.getAllAuthors().add(author10);

        // Setting many-to-many relationships
        author1.addArticle(article1); // Elon Musk writes AI Revolution
        author3.addArticle(article2); // Nadella Satya writes Quantum Computing
        author4.addArticle(article3); // Neil deGrasse Tyson writes Space Exploration
        author5.addArticle(article4); // Jane Goodall writes Genetic Engineering
        author6.addArticle(article5); // Margaret Atwood writes Postmodernism in Fiction
        author7.addArticle(article6); // Haruki Murakami writes Shakespeare in the 21st Century
        author8.addArticle(article7); // Anderson Cooper writes Global Economic Shifts
        author9.addArticle(article8); // Christiane Amanpour writes Climate Change Impact
        author10.addArticle(article9); // Fareed Zakaria writes Political Changes in 2024
        author10.addArticle(article8); // Fareed Zakaria writes Climate Change Impact




    }

}
