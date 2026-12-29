package com.cvr.moviesongapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 100, message = "Title is required")
    private String title;

    @NotBlank(message = "Language is required")
    private String language;

    @NotNull(message = "Release year must be between 1900 and 2100")
    @Min(value = 1900, message = "Release year must be between 1900 and 2100")
    @Max(value = 2100, message = "Release year must be between 1900 and 2100")
    private Integer releaseYear;

    @NotBlank(message = "Director is required")
    @Size(min = 2, max = 60, message = "Director is required")
    private String director;

    public Movie() {
    }

    public Movie(String title, String language, Integer releaseYear, String director) {
        this.title = title;
        this.language = language;
        this.releaseYear = releaseYear;
        this.director = director;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }
}