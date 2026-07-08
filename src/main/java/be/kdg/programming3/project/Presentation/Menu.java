package be.kdg.programming3.project.Presentation;
import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Presentation.modifyDatabase.ModifyArticles;
import be.kdg.programming3.project.Presentation.modifyDatabase.ModifyAuthors;
import be.kdg.programming3.project.Presentation.modifyDatabase.ModifyMagazine;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.AuthorService;
import be.kdg.programming3.project.Service.MagazineService;
import be.kdg.programming3.project.config.DataFactory;
import be.kdg.programming3.project.Domain.Genre;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.Scanner;
@Component
public class Menu implements CommandLineRunner {

    private static final  Scanner scanner = new Scanner(System.in);
    private static final Logger logger = LoggerFactory.getLogger(Menu.class);
    private  final ModifyArticles modifyArticles ;
    private final ModifyAuthors modifyAuthors ;
    private final ModifyMagazine modifyMagazine ;
    private final ArticleService articleService;
    private final AuthorService authorService;
    private final MagazineService magazineService;


    public Menu (ModifyArticles modifyArticles, ModifyAuthors modifyAuthors, ModifyMagazine modifyMagazine, ArticleService articleService, AuthorService authorService, MagazineService magazineService, ModifyMagazine modifyMagazine1) {
        this.modifyMagazine = new ModifyMagazine(magazineService,articleService);
        this.modifyArticles = new ModifyArticles(articleService,magazineService,authorService,modifyAuthors);
        this.modifyAuthors = new ModifyAuthors(authorService);
        this.articleService = articleService;
        this.authorService = authorService;
        this.magazineService = magazineService;

    }

    public void start(){
        logger.info("Application started");

        while(true) {
            logger.debug("Displaying main menu options.");
            // Show the menu
            System.out.println("What would you like to do?");
            System.out.println("==========================");
            System.out.println("0) Quit");
            System.out.println("1) Show all articles");
            System.out.println("2) Show articles by magazine genre");
            System.out.println("3) Show all authors");
            System.out.println("4) Show authors elder than 40 and American");
            System.out.println("5) would like to modify database");
            System.out.println("6) Show all magazines");
            System.out.println("7) Find magazine by ID");
            System.out.println("8) Show articles by magazine");
            System.out.println("9) Show articles by author");
            System.out.println("10)Would you like to add Magazine");
            System.out.println("11)Would you like to remove delete Magazine");
            System.out.println("12)Would you like to update Magazine");
            System.out.println("13)Would you like to add article to magazine");
            System.out.println("14)Would you like to FindingArticlesByTheirTitle");

            System.out.print("Choice (0-13): ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline character

           // logger.info("User selected option: {}", choice);
            switch (choice) {
                case 1:
                    showAllArticles();
                    break;
                case 2:
                    showArticlesByGenre(scanner);
                    break;
                case 3:
                    showAllAuthors();
                    break;
                case 4:showAuthorsByFilter();
                    break;
                case 5:modifyDatabase();
                    break;
                case 6:showAllMagazines();
                break;
                case 7:
                    findMagazineById(scanner); // New functionality
                    break;
                case 8:
                    showArticlesByMagazine(scanner);
                    break;
                case 9:
                    showArticlesByAuthor(scanner);
                    break;
                case 10:
                    modifyMagazine.addMagazine();
                    break;
                case 11:
                    modifyMagazine.deleteMagazineById();
                    break;
                case 12:
                    modifyMagazine.updateMagazine();
                case 13:
                    modifyMagazine.addArticleToMagazine();
                    break;
                case 14:
                    FindingArticlesByTheirTitle();
                    break;
                case 0:
                    System.out.println("Exiting the application...");
                    break;
                default:
                   // logger.warn("User selected an invalid option: {}", choice);
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private void FindingArticlesByTheirTitle(){
        System.out.println("Please enter the title of the Article you want to find :");
        String typedTitle = scanner.nextLine();
        Article articleFound= articleService.findArticleByTitle(typedTitle);
        System.out.println("The article found :" +articleFound);

    }
    public  void  modifyDatabase(){
        logger.debug("Entering modify database menu.");
        System.out.println("1)Would you like to add author");
        System.out.println("2)Would you like to remove author");
        System.out.println("3)Would you like to update author");
        System.out.println("4)Would you like to add  Article");
        System.out.println("5)Would you like to remove Article");
        System.out.println("6)Would you like to update  Article");
        System.out.println("7)Would you like to add Author to Article");
      System.out.println("0)Would you like to exit the program ");
        int choice=scanner.nextInt();
        switch (choice) {
            case 1:
                modifyAuthors.addAuthor();
                break;
            case 2:
                modifyAuthors.removeAuthor();
                break;
            case 3:
               modifyAuthors.updateAuthor();
                break;
            case 4:
                modifyArticles.addArticles();
                break;
            case 5:
                modifyArticles.removeArticles();
                break;
            case 6:
                modifyArticles.updateArticle();
                break;
            case 7:
                modifyArticles.addArticleToAuthor();
            case 0:
                System.out.println("Exiting the application...");
                break;
            default:
                System.out.println("Invalid choice, please try again.");
        }





    }

    // Show all articles
    private  void showAllArticles() {
        logger.debug("Displaying all articles.");
        System.out.println("All Articles");
        System.out.println("============");
        articleService.getAllArticles().forEach(System.out::println);
    }
    //show all the magaziens
    private void showAllMagazines() {
        logger.debug("Fetching all magazines.");
        System.out.println("List of all magazines:");
       magazineService.showAllMagazines().forEach(System.out::println);
    }
    private void findMagazineById(Scanner scanner) {
        System.out.print("Enter the ID of the magazine: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        try {
            Magazine magazine = magazineService.findMagazineById(id); // Use your service/repository
            System.out.println("Magazine found:");
            System.out.println(magazine); // Display the magazine details (calls `toString()`)
        } catch (RuntimeException e) {
            System.err.println(e.getMessage()); // Print error message if magazine not found
        }
    }




    // Show articles filtered by magazine genre
    private  void showArticlesByGenre(Scanner scanner) {
        logger.debug("Displaying articles filtered by genre.");
        System.out.println("Select a genre:");
        System.out.println("1 = TECHNOLOGY");
        System.out.println("2 = SCIENCE");
        System.out.println("3 = LITERATURE");
        System.out.println("4 = NEWS");
        System.out.print("Choice (1-4): ");
        int genreChoice = scanner.nextInt();
        scanner.nextLine();  // Consume newline character

        Genre selectedGenre;
        switch (genreChoice) {
            case 1:
                selectedGenre = Genre.TECHNOLOGY;
                break;
            case 2:
                selectedGenre = Genre.SCIENCE;
                break;
            case 3:
                selectedGenre = Genre.LITERATURE;
                break;
            case 4:
                selectedGenre = Genre.NEWS;
                break;
            default:
                System.out.println("Invalid genre selected. Returning to menu.");
                return;
        }

        System.out.println("Articles in genre: " + selectedGenre);
        System.out.println("===============================");
        articleService.getAllArticles().stream().filter(a->a.getMagazine().getGenre().equals(selectedGenre)).forEach(System.out::println);

    }
    // Show all authors
    private  void showAllAuthors() {
        logger.debug("Displaying all authors.");
        System.out.println("All Authors");
        System.out.println("===========");
        authorService.getAllAuthors().forEach(System.out::println);

    }

    // Show authors filtered by name and/or date of birth
    private  void showAuthorsByFilter( ) {
        authorService.getAllAuthors().stream().filter(a-> a.getage()>40).filter(a->a.getNationality().equals("American")).forEach(System.out::println);

    }
    // Show articles by magazine ID
    private void showArticlesByMagazine(Scanner scanner) {
        magazineService.showAllMagazines().stream().forEach(System.out::println);
        System.out.print("Enter the magazine ID: ");
        int magazineId = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        List<Article> articles = articleService.findAllArticlesByMagazine(magazineId);
        if (articles.isEmpty()) {
            System.out.println("No articles found for this magazine.");
        } else {
            System.out.println("Articles for Magazine ID " + magazineId + ":");
            articles.forEach(System.out::println);
        }
    }

    // Show articles by author ID
    private void showArticlesByAuthor(Scanner scanner) {
        authorService.getAllAuthors().stream().forEach(System.out::println);
        System.out.print("Enter the author ID: ");
        int authorId = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        List<Article> articles = articleService.findAllArticlesByAuthor(authorId);
        if (articles.isEmpty()) {
            System.out.println("No articles found for this author.");
        } else {
            System.out.println("Articles by Author ID " + authorId + ":");
            articles.forEach(System.out::println);
        }
    }




    @Override
    public void run(String... args) throws Exception {
        logger.info("Seeding data and starting application.");
        DataFactory.seed();
        start();
    }

}


