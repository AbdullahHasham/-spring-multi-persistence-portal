package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Genre;
import be.kdg.programming3.project.Service.ArticleService;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/index")
public class ArticleController {

    private final ArticleService articleService;
    private final MessageSource messageSource;

    private final Logger logger= LoggerFactory.getLogger(ArticleController.class);

    public ArticleController(ArticleService articleService,MessageSource messageSource) {
        this.articleService = articleService;
        this.messageSource = messageSource;
    }


    @GetMapping
    public String showArticle(@RequestParam(value = "genre", required = false) Genre genre,Model model, HttpSession session) {
        if (genre != null) {
            logger.info("Fetching articles for genre: {}", genre);
            List<Article> filteredArticles = articleService.getAllArticles()
                    .stream()
                    .filter(article -> article.getMagazine() != null && article.getMagazine().getGenre() == genre)
                    .toList();
            model.addAttribute("article", filteredArticles);

        } else {
            logger.info("Fetching all articles");
        model.addAttribute("Article",articleService.getAllArticles());}
        SessionHistoryController.trackPageVisit(session,"Home");

        return "index";
    }

    //added  to see the details of the cards
    @GetMapping("{id}")
    public String getArticleDetails(@PathVariable int id, Model model,HttpSession session) {
        logger.debug("Fetching details for article with ID: {}", id);
        Article article = articleService.findArticleById(id);

        // Handling null articles gracefully
        if (article == null) {
            logger.warn("Article with ID {} not found.", id);
            model.addAttribute("errorMessage", "Article not found.");
            return "articleDetails";
        }
        model.addAttribute("article", article);
        model.addAttribute("authors", article.getAuthors());
        SessionHistoryController.trackPageVisit(session,"Home");

        return "articleDetails"; // The corresponding Thymeleaf view
    }

    @PostMapping("/{id}/delete")
    public String deleteArticle(@PathVariable int id) {
        logger.info("Deleting article with ID: {}", id);
        articleService.removeArticle(id);
        return "redirect:/index"; // Redirect back to the articles list
    }


}
