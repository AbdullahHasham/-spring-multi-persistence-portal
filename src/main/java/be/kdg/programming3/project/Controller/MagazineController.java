package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Service.MagazineService;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/magazine")
public class MagazineController {

    private final MagazineService magazineService;
    private final MessageSource messageSource;

    private final Logger logger = LoggerFactory.getLogger(MagazineController.class);

    public MagazineController(MagazineService magazineService, MessageSource messageSource) {
        this.magazineService = magazineService;
        this.messageSource = messageSource;
    }

    // Display all magazines or filter by genre
    @GetMapping
    public String showMagazines(@RequestParam(value = "genre", required = false) Genre genre, Model model, HttpSession session) {
        if (genre != null) {
            logger.info("Fetching magazines for genre: {}", genre);
            List<Magazine> filteredMagazines = magazineService.showAllMagazines()
                    .stream()
                    .filter(magazine -> magazine.getGenre() == genre)
                    .toList();
            model.addAttribute("magazines", filteredMagazines);
        } else {
            logger.info("Fetching all magazines");
            model.addAttribute("magazines", magazineService.showAllMagazines());}
        SessionHistoryController.trackPageVisit(session, "Magazines");

        return "magazine"; // Corresponding Thymeleaf view
    }
}
