package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Presentation.viewModel.ArticleViewModel;
import be.kdg.programming3.project.Service.ArticleService;
import be.kdg.programming3.project.Service.MagazineService;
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
@RequestMapping("/index/addArticle")
public class AddArticleController {

    private final ArticleService articleService;


    private final Logger logger= LoggerFactory.getLogger(AddArticleController.class);
    private final MagazineService magazineService;

    public AddArticleController(ArticleService articleService, MagazineService magazineService) {
        this.articleService = articleService;
        this.magazineService = magazineService;
    }




    @GetMapping()
    public String addNewArticleForm(Model model, HttpSession session ) {
        logger.info("Navigating to add new article page");
        model.addAttribute("magazines", magazineService.showAllMagazines());
        model.addAttribute("articleViewModel", new ArticleViewModel());
        SessionHistoryController.trackPageVisit(session,"AddArticle");

        return "addArticle";
    }


    @PostMapping("")
    public String processArticle(@Valid @ModelAttribute("articleViewModel")ArticleViewModel viewModel, BindingResult result,Model model, HttpSession session) {
        logger.debug("Processing new article");
        logger.info("Processing new article: {}", viewModel.getTitle());

        if (result.hasErrors()) {
            result.getAllErrors().forEach(error -> logger.error(error.toString()));

            // Re-add the magazines to the model in case of validation errors
            model.addAttribute("magazines", magazineService.showAllMagazines());
            SessionHistoryController.trackPageVisit(session, "addArticle");
            return "addArticle";
        }

        // Retrieve the selected magazine
        Magazine magazine = magazineService.findMagazineById(viewModel.getMagazineId());
        articleService.addArticle(new Article(viewModel.getTitle(),viewModel.getWordCount(),magazine));
        logger.debug("Article successfully Added");
        return "redirect:/index";
    }
}
