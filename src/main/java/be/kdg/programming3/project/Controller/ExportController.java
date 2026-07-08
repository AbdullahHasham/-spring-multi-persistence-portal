package be.kdg.programming3.project.Controller;

import be.kdg.programming3.project.Service.ExportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExportController {
    private final ExportService exportService;

    public ExportController(ExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/export/articles")
    public ResponseEntity<String> exportArticles() {
        String json = exportService.exportArticlesToJson();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setContentDispositionFormData("attachment", "articles.json");
        return new ResponseEntity<>(json, headers, HttpStatus.OK);
    }

    @GetMapping("/export/authors")
    public ResponseEntity<String> exportAuthors() {
        String json = exportService.exportAuthorsToJson();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setContentDispositionFormData("attachment", "authors.json");
        return new ResponseEntity<>(json, headers, HttpStatus.OK);
    }
}
