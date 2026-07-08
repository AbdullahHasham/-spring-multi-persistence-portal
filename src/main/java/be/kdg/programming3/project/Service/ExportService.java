package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Article;
import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.dto.ArticleDTO;
import be.kdg.programming3.project.Domain.dto.AuthorDTO;
import be.kdg.programming3.project.config.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExportService {
    private final Gson gson;
    private final ArticleService articleService;
    private final AuthorService authorService;

    public ExportService(Gson gson, ArticleService articleService, AuthorService authorService) {
        this.gson = new GsonBuilder().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).setPrettyPrinting().create();
        this.articleService = articleService;
        this.authorService = authorService;
    }

    public String exportArticlesToJson() {
        List<Article> articles = articleService.getAllArticles();
        List<ArticleDTO> articleDTOS = articles.stream().map(this::toDTO).collect(Collectors.toList());
        return gson.toJson(articleDTOS);
    }

    public String exportAuthorsToJson() {
        List<Author> authors = authorService.getAllAuthors();
        List<AuthorDTO> authorDTOS = authors.stream().map(this::toDTO).collect(Collectors.toList());
        return gson.toJson(authorDTOS);
    }

    private ArticleDTO toDTO(Article article) {
        ArticleDTO articleDTO = new ArticleDTO();
        articleDTO.setId(article.getId());
        articleDTO.setTitle(article.getTitle());
        articleDTO.setWordCount(article.getWordCount());
        articleDTO.setMagazineName(article.getMagazine() != null ? article.getMagazine().getName() : null);
        articleDTO.setAuthors(article.getAuthors().stream().map(Author::getName).collect(Collectors.toList()));
        return articleDTO;
    }

    private AuthorDTO toDTO(Author author) {
        AuthorDTO authorDTO = new AuthorDTO();
        authorDTO.setId(author.getId());
        authorDTO.setName(author.getName());
        authorDTO.setDateOfBirth(author.getDateOfBirth());
        authorDTO.setGender(author.getGender());
        authorDTO.setNationality(author.getNationality());
        authorDTO.setArticles(author.getArticles().stream().map(Article::getTitle).collect(Collectors.toList()));
        return authorDTO;
    }
}
