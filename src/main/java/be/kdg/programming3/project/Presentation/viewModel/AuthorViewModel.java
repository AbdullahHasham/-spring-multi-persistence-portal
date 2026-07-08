package be.kdg.programming3.project.Presentation.viewModel;

import be.kdg.programming3.project.Domain.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;



public class AuthorViewModel {
    @NotNull(message = "Name is mandatory!")
    @Size(min = 5, max = 25, message = "Name should have a length between 5- 25 characters!")
    private String name;

    @NotNull(message = "Gender is mandatory!")
    private Gender gender;

    @NotNull(message = "Date of Birth is mandatory!")
    @Past(message = "Date of Birth must be a past date!")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Nationality is mandatory!")
    @Size(min = 5, max = 30, message = "Nationality should have a length between 5 - 30 characters!")
    private String nationality;

    public AuthorViewModel() {
    }

    public AuthorViewModel(String name, Gender gender, LocalDate dateOfBirth, String nationality) {
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public  Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
}
