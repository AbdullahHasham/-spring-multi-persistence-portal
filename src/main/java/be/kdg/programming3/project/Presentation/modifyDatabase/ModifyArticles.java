package be.kdg.programming3.project.Presentation.modifyDatabase;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.AuthorService;
import be.kdg.programming3.project.Service.MagazineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
public class ModifyArticles {
    private final AuthorService authorService;
    private MagazineService magazineService;
    private ArticleService articleService;
    private final ModifyAuthors modifyAuthors;
    Scanner scanner = new Scanner(System.in);
    Logger logger = LoggerFactory.getLogger(ModifyArticles.class);

    @Autowired
    public ModifyArticles(ArticleService articleService, MagazineService magazineService, AuthorService authorService, ModifyAuthors modifyAuthors) {
        this.articleService = articleService;
        this.magazineService = magazineService;
        this.authorService = authorService;
        this.modifyAuthors = modifyAuthors;
    }

    public void addArticles() {
        logger.debug("Adding articles");
        System.out.println("Please enter the title of the article you would like to add: ");
        String title = scanner.nextLine();

        System.out.println("Please enter the total words in the article you would like to add: ");
        int wordCount = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Select a magazine to add this article to:");
        System.out.println("1. Tech Today");
        System.out.println("2. Science Digest");
        System.out.println("3. Literary World");
        System.out.println("4. Global News");
        System.out.print("Choice (1-4): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        Magazine selectedMagazine;
        switch (choice) {
            case 1 -> selectedMagazine = new Magazine(1, "Tech Today", Genre.TECHNOLOGY, LocalDate.of(2024, 1, 15));
            case 2 -> selectedMagazine = new Magazine(2, "Science Digest", Genre.SCIENCE, LocalDate.of(2024, 2, 10));
            case 3 -> selectedMagazine = new Magazine(3, "Literary World", Genre.LITERATURE, LocalDate.of(2024, 3, 20));
            case 4 -> selectedMagazine = new Magazine(4, "Global News", Genre.NEWS, LocalDate.of(2024, 4, 5));
            default -> {
                System.out.println("Invalid choice! Returning to the menu.");
                return;
            }
        }

        // Add the article to the selected magazine
        logger.info("Adding article to magazine: {}");
        Article newArticle = new Article(title, wordCount, selectedMagazine);
        articleService.addArticle(newArticle);
        logger.info("Article added: {}", newArticle);
        System.out.println("would you like to add an author to this article? y ");
        String answer = scanner.next();
        if (answer.equalsIgnoreCase("y")) {
            logger.info("Adding author to article: {}", newArticle);
            scanner.nextLine();
            addArticleToAuthor();
        } else {
            System.out.println("Article added without an author");

        }
        System.out.println("Article added: " + newArticle);

    }

    public void removeArticles() {
        logger.debug("removing articles");
        System.out.println("Please enter the id  of the article you would like to remove");
        int id = Integer.parseInt(scanner.nextLine());
        articleService.removeArticle(id);
    }

    public void updateArticle() {
        System.out.print("Enter article ID: ");
        Scanner scanner = new Scanner(System.in);
        int id = scanner.nextInt();
        System.out.print("Enter new article title: ");
        String title = scanner.next();
        System.out.print("Enter word count: ");
        int wordCount = scanner.nextInt();
        Article oldArticle = articleService.findArticleById(id);
        oldArticle.setTitle(title);
        oldArticle.setWordCount(wordCount);
        oldArticle.setAuthors(oldArticle.getAuthors());
        oldArticle.setMagazine(oldArticle.getMagazine());
        System.out.println("Would you like to add (a) or remove (r) author to/from this article? a or r ");
        String answer = scanner.next();
        if (answer.equalsIgnoreCase("a")) {
            scanner.nextLine();
            System.out.println("Existing author (e) or new author (n)?");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("n")) {
                modifyAuthors.addAuthor();
                Author author = authorService.getAllAuthors().getLast();
                oldArticle.addAuthor(author);
                author.addArticle(oldArticle);
            } else if (choice.equalsIgnoreCase("e")) {
                authorService.getAllAuthors().forEach(System.out::println);
                System.out.println("Please enter the author ID: ");
                int authorId = Integer.parseInt(scanner.nextLine());
                Author author = authorService.findAuthorById(authorId);
                oldArticle.addAuthor(author);
                author.addArticle(oldArticle);
            }
        } else if (answer.equalsIgnoreCase("r")) {
            oldArticle.getAuthors().forEach(System.out::println);
            scanner.nextLine();
            System.out.println("Please enter the author ID: ");
            int authorId = Integer.parseInt(scanner.nextLine());
            Author author = authorService.findAuthorById(authorId);
            logger.info("Removing author: {}", author);
            oldArticle.getAuthors().remove(author);
            System.out.println("before" + author.getArticles());
            author.getArticles().remove(oldArticle);
            System.out.println();
            System.out.println("after" + author.getArticles());
        }
        articleService.updateArticle(oldArticle);
        System.out.println("Article updated..." + oldArticle);
    }


    public void addArticleToAuthor() {
        articleService.getAllArticles().forEach(System.out::println);
        System.out.println("Please enter the id of the article you would like to add: ");
        int articleId;
        try {
            articleId = Integer.parseInt(scanner.nextLine().trim()); // Use trim() to avoid accidental spaces
        } catch (NumberFormatException e) {
            System.out.println("Invalid article ID. Please enter a valid integer.");
            return;
        }
        Article article = articleService.findArticleById(articleId);
        authorService.getAllAuthors().forEach(System.out::println);
        System.out.println("Please enter the author ID: ");
        int authorId = Integer.parseInt(scanner.nextLine());
        Author author = authorService.findAuthorById(authorId);
        article.addAuthor(author);
        author.addArticle(article);
        articleService.updateArticle(article);
        System.out.println("Article added to author: " + article);
    }


}
