package be.kdg.programming3.project.Presentation.viewModel;

import be.kdg.programming3.project.Domain.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public class MagazineViewModel {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Genre is required")
    private Genre genre;

    @NotNull(message = "Publish date is required")
    @PastOrPresent(message = "Publish date cannot be in the future")
    private LocalDate publishDate;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }
}
