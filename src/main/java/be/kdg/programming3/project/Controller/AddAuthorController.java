package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Presentation.viewModel.AuthorViewModel;
import be.kdg.programming3.project.Service.AuthorService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.stereotype.Controller
@RequestMapping("/author/addAuthor")
public class AddAuthorController {

    private final AuthorService authorService;
    private static final Logger logger = LoggerFactory.getLogger(AddAuthorController.class);

    public AddAuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }


    @GetMapping()
    public String addNewAuthor(Model model, HttpSession session) {
        logger.info("Navigating to add new author page");
        model.addAttribute("authorViewModel", new AuthorViewModel());//change this line
        SessionHistoryController.trackPageVisit(session,"addAuthor");

        return "addAuthor";
    }


    @PostMapping()
    public String processAuthor(@Valid @ModelAttribute("authorViewModel")AuthorViewModel viewModel, BindingResult  result,Model model) {

        logger.debug("Processing new author");

        if (result.hasErrors()) {
            logger.debug("Validation errors occurred:");
            result.getAllErrors().forEach(error -> logger.error(error.toString()));
            return "addAuthor"; // Return the form with errors
        }

        logger.info("Validation successfrul, adding a new author ");
        int id= (int) authorService.getAllAuthors().stream().count()+1;
        Author newAuthor = new Author(
                id,
                viewModel.getName(),
                viewModel.getGender(),
                viewModel.getDateOfBirth(),
                viewModel.getNationality()
        );

        authorService.addAuthor(newAuthor);
        logger.info("Author successfully added: {}", newAuthor);
        //logger for confirmation that the new author is added
        logger.info("Navigating to all authors page");
        return "redirect:/author";
    }
}
