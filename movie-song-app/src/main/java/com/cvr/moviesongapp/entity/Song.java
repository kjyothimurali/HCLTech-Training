package com.cvr.moviesongapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "song")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Song title is required")
    @Size(min = 1, max = 100, message = "Song title is required")
    private String title;

    @NotBlank(message = "Singer is required")
    @Size(min = 2, max = 60, message = "Singer is required")
    private String singer;

    @NotBlank(message = "Music director is required")
    @Size(min = 2, max = 60, message = "Music director is required")
    private String musicDirector;

    @NotNull(message = "Duration must be between 1 and 600 seconds")
    @Min(value = 1, message = "Duration must be between 1 and 600 seconds")
    @Max(value = 600, message = "Duration must be between 1 and 600 seconds")
    private Integer durationSeconds;

    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_id", nullable = false)
    @NotNull(message = "Movie is required")
    private Movie movie;

    public Song() {
    }

    public Song(String title, String singer, String musicDirector, Integer durationSeconds, Movie movie) {
        this.title = title;
        this.singer = singer;
        this.musicDirector = musicDirector;
        this.durationSeconds = durationSeconds;
        this.movie = movie;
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

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    public String getMusicDirector() {
        return musicDirector;
    }

    public void setMusicDirector(String musicDirector) {
        this.musicDirector = musicDirector;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}