package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Presentation.viewModel.MagazineViewModel;
import be.kdg.programming3.project.Service.MagazineService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/magazine/addMagazine")
public class AddMagazineController {

    private final MagazineService magazineService;

    private final Logger logger = LoggerFactory.getLogger(AddMagazineController.class);

    public AddMagazineController(MagazineService magazineService) {
        this.magazineService = magazineService;
    }

    @GetMapping()
    public String addNewMagazineForm(Model model, HttpSession session) {
        logger.info("Navigating to add new magazine page");
        model.addAttribute("magazineViewModel", new MagazineViewModel());
        model.addAttribute("genre", Genre.values());

        SessionHistoryController.trackPageVisit(session, "AddMagazine");

        return "addMagazine";
    }


    @PostMapping("")
    public String processMagazine(@Valid @ModelAttribute("magazineViewModel") MagazineViewModel viewModel,
            BindingResult result,
            Model model,
            HttpSession session) {
        logger.debug("Processing new magazine");
        logger.info("Processing new magazine: {}", viewModel.getName());

        if (result.hasErrors()) {
            result.getAllErrors().forEach(error -> logger.error(error.toString()));
            model.addAttribute("genre", Genre.values());
            SessionHistoryController.trackPageVisit(session, "AddMagazine");
            return "addMagazine";
        }
        magazineService.addMagazine(new Magazine(viewModel.getName(), viewModel.getGenre(), viewModel.getPublishDate()));
        logger.debug("Magazine successfully added");
        return "redirect:/magazine";
    }
}
