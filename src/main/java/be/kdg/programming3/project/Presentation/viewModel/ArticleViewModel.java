package be.kdg.programming3.project.Presentation.viewModel;

import be.kdg.programming3.project.Domain.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ArticleViewModel {

    @NotBlank(message = "Title is mandatory!")
    @Size(max = 25, message = "Title should not exceed 25 characters!")
    private String title;

    @NotNull(message = "Word count is mandatory!")
    @Positive(message = "Word count must be a positive number!")
    private Integer wordCount;

    @NotNull(message = "Magazine selection is mandatory!")
    private Integer magazineId; // Changed to Integer to handle null validation

    public Integer getMagazineId() {
        return magazineId;
    }

    public void setMagazineId(Integer magazineId) {
        this.magazineId = magazineId;
    }

    public ArticleViewModel() {}

    public ArticleViewModel( String title, int wordCount, Integer magazineId) {

        this.title = title;
        this.wordCount = wordCount;
        this.magazineId = magazineId;
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getWordCount() {
        return wordCount;
    }


    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }
}
