package be.kdg.programming3.project.Presentation.modifyDatabase;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Gender;
import be.kdg.programming3.project.Service.AuthorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
public class ModifyAuthors {

    private AuthorService authorService;
    Scanner scanner = new Scanner(System.in);
    Logger logger= LoggerFactory.getLogger(ModifyAuthors.class);

    @Autowired
    public ModifyAuthors(AuthorService authorService) {
        this.authorService = authorService;

    }
    public void addAuthor() {
        logger.info("adding author");
        System.out.println("Please Enter The Name of the Author:");
        String authorName = scanner.nextLine();
        System.out.println("Please Enter the Gender of the Author;");
        Gender gender = Gender.valueOf(scanner.nextLine());
        System.out.println("Please Enter the Nationality of the Author;");
        String Nationality = scanner.nextLine();
        System.out.print("Enter new Author birth year: ");
        int birthYear = scanner.nextInt();
        System.out.print("Enter new Author birth month: ");
        int birthMonth = scanner.nextInt();
        System.out.print("Enter new Author birth day: ");
        int birthDay = scanner.nextInt();
        Author author=new Author(authorName,gender, LocalDate.of(birthYear,birthMonth,birthDay),Nationality);
        authorService.addAuthor(author);
        System.out.println("Author added..." +author);

    }
    public void removeAuthor() {
        logger.info("removing author");
        System.out.println("please enter the ID of the Author you want to remove");
        int id = scanner.nextInt();
        authorService.removeAuthor(id);
        System.out.println("Author Delated......; ");
    }
    public void updateAuthor(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter the ID of the Author you want to update");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Please Enter The Name of the Author:");
        String authorName = scanner.nextLine();
        System.out.println("Please Enter the Gender of the Author;");
        Gender gender = Gender.valueOf(scanner.nextLine());
        System.out.print("Enter new Author birth year: ");
        int birthYear = scanner.nextInt();
        System.out.print("Enter new Author birth month: ");
        int birthMonth = scanner.nextInt();
        System.out.print("Enter new Author birth day: ");
        int birthDay = scanner.nextInt();
        System.out.println("Please Enter the New Nationality of the Author:");
        String Nationality = scanner.next();
        Author oldAuthor=authorService.findAuthorById(id);
        oldAuthor.setArticles(oldAuthor.getArticles());
        oldAuthor.setName(authorName);
        oldAuthor.setGender(gender);
        oldAuthor.setDateOfBirth(LocalDate.of(birthYear,birthMonth,birthDay));
        oldAuthor.setNationality(Nationality);
        authorService.updateAuthor(oldAuthor);
        System.out.println("Author updated..."+oldAuthor);

    }

}
