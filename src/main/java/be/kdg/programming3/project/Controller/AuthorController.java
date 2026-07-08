package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Service.AuthorService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/author")
public class AuthorController {

    private final AuthorService authorService;
    private static final Logger logger = LoggerFactory.getLogger(AuthorController.class);

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }


    @GetMapping
    public String showAuthors(Model model, HttpSession session) {
        logger.info("Fetching all authors");
        model.addAttribute("Author", authorService.getAllAuthors());
        SessionHistoryController.trackPageVisit(session,"author");
        return "author";
    }
    //added by me to see the details of the cards
    @GetMapping("{id}")
    public String getAuthorDetails(@PathVariable int id, Model model, HttpSession session) {
        logger.debug("Fetching details for author with ID: {}", id);
        Author author = authorService.findAuthorById(id);
        // Handling null authors gracefully
        if (author == null) {
            logger.warn("Author with ID {} not found.", id);
            model.addAttribute("errorMessage", "Author not found.");
            return "authorDetails"; //
        }
        model.addAttribute("author", author);
        model.addAttribute("articles", author.getArticles()); // Assuming Author has a `getArticles` method
        SessionHistoryController.trackPageVisit(session, "author");

        return "authorDetails"; // The corresponding Thymeleaf view
    }
    @PostMapping("/{id}/delete")
    public String deleteAuthor(@PathVariable int id) {
        logger.info("Deleting author with ID: {}", id);
        authorService.removeAuthor(id);
        return "redirect:/author"; // Redirect back to the authors list
    }

}


