package be.kdg.programming3.project.Presentation.modifyDatabase;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.MagazineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
public class ModifyMagazine {

    private MagazineService magazineService;
    private ArticleService articleService;
    Scanner scanner = new Scanner(System.in);
    Logger logger = LoggerFactory.getLogger(ModifyMagazine.class);
    @Autowired
    public ModifyMagazine(MagazineService magazineService,ArticleService articleService) {
        this.magazineService = magazineService;
        this.articleService = articleService;
    }


    public void deleteMagazineById() {
        logger.debug("Deleting magazine ID: " );
        magazineService.showAllMagazines().forEach(System.out::println);
        System.out.println("Enter the ID of the magazine: ");
        int magazineId = scanner.nextInt();
        scanner.nextLine();
        magazineService.removeMagazine(magazineId);
    }
    public void addMagazine() {
        logger.info("Adding a new magazine");
        // Prompt for magazine name
        System.out.println("Enter the name of the magazine: ");
        String magazineName = scanner.nextLine();

        System.out.println("Enter the new genre of the magazine :");
        System.out.println("1. Technology");
        System.out.println("2. Science");
        System.out.println("3. Literature");
        System.out.println("4. News");
        System.out.print("Choice (1-4): ");
        Genre genre;
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            genre = switch (choice) {
                case 1 -> Genre.TECHNOLOGY;
                case 2 -> Genre.SCIENCE;
                case 3 -> Genre.LITERATURE;
                case 4 -> Genre.NEWS;
                default -> throw new IllegalArgumentException("Invalid genre choice");
            };
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid genre selected. Operation aborted.");
            logger.warn("Invalid genre selected.");
            return;
        }

        // Prompt for publish date
        System.out.println("Enter the publish date of the magazine : ");
        System.out.print("Enter publish  year: ");
        int Year = scanner.nextInt();
        System.out.print("Enter publish month: ");
        int Month = scanner.nextInt();
        System.out.print("Enter publish day: ");
        int Day = scanner.nextInt();
        LocalDate publishDate=LocalDate.of(Year, Month, Day);
        // Create and log the magazine
        Magazine magazine = new Magazine( magazineName, genre, publishDate);
        logger.info("Magazine creating: " + magazine);
        magazineService.addMagazine(magazine);
        logger.debug("Magazine added: " + magazine);
        addArticleToMagazine();
        System.out.println("Magazine added successfully!" +magazine);
    }


    public void updateMagazine() {
        logger.info("Updating a magazine");
        magazineService.showAllMagazines().forEach(System.out::println);
        System.out.println("Enter the ID of the magazine you want to update:");
        int magazineId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Magazine magazine = magazineService.findMagazineById(magazineId);

        System.out.println("Enter the new name of the magazine (leave blank to keep current):");
        String magazineName = scanner.nextLine();
        if (!magazineName.isBlank()) {
            magazine.setName(magazineName);
        }

        System.out.println("Enter the new genre of the magazine (leave blank to keep current):");
        System.out.println("1. Technology");
        System.out.println("2. Science");
        System.out.println("3. Literature");
        System.out.println("4. News");
        System.out.print("Choice (1-4): ");
        String genreChoice = scanner.nextLine();
        if (!genreChoice.isBlank()) {
            try {
                int choice = Integer.parseInt(genreChoice);
                Genre newGenre = switch (choice) {
                    case 1 -> Genre.TECHNOLOGY;
                    case 2 -> Genre.SCIENCE;
                    case 3 -> Genre.LITERATURE;
                    case 4 -> Genre.NEWS;
                    default -> throw new IllegalArgumentException("Invalid genre choice");
                };
                magazine.setGenre(newGenre);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid genre selected. Keeping current genre.");
            }
        }

        System.out.println("Enter the publish date:");
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Month: ");
        int month = scanner.nextInt();
        System.out.print("Day: ");
        int day = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        LocalDate publishDate;
        try {
            publishDate = LocalDate.of(year, month, day);
            magazine.setPublishDate(publishDate);
        } catch (Exception e) {
            System.out.println("Invalid date! Operation aborted.");
            logger.warn("Invalid publish date.");
            return;
        }
        magazineService.updateMagazine(magazine);
        System.out.println("Magazine updated successfully: " + magazine);
    }
    public void addArticleToMagazine() {
        articleService.getAllArticles().forEach(System.out::println);
        System.out.println("Please enter the ID of the article you would like to add: ");

        int articleId;
        try {
            articleId = Integer.parseInt(scanner.nextLine().trim()); // Use trim() to avoid accidental spaces
        } catch (NumberFormatException e) {
            System.out.println("Invalid article ID. Please enter a valid integer.");
            return;
        }

        Article article = articleService.findArticleById(articleId);
        if (article == null) {
            System.out.println("Article not found. Please enter a valid article ID.");
            return;
        }

        magazineService.showAllMagazines().forEach(System.out::println);
        System.out.println("Please enter the ID of the magazine to which you'd like to add this article: ");

        int magazineId;
        try {
            magazineId = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid magazine ID. Please enter a valid integer.");
            return;
        }

        magazineService.showAllMagazines().forEach(System.out::println);
        Magazine magazine = magazineService.findMagazineById(magazineId);
        if (magazine == null) {
            System.out.println("Magazine not found. Please enter a valid magazine ID.");
            return;
        }
        article.setMagazine(magazine);
        magazine.addArticle(article);
        articleService.updateArticle(article);
        logger.info("Magazine added successfully.");
        System.out.println("Article successfully added to magazine: " + article);
    }

}

