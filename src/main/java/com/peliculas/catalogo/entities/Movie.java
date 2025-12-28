package com.peliculas.catalogo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "movies")
public class Movie implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotEmpty(message ="Tittle cannot be empty")
    private String tittle;

    @Column(name = "release_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message ="Release Date cannot be empty")
    private LocalDate releaseDate;
    @ManyToOne
    @NotNull(message ="Gender cannot be empty")
    private Gender gender;
    @ManyToMany
    private List<Actor> actors;
    @Column(name = "movie_image")
    private String movieImage;

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle){
        this.tittle = tittle;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate){
        this.releaseDate = releaseDate;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender){
        this.gender = gender;
    }

    public List<Actor> getActors() {
        return actors;
    }

    public void setActors(List<Actor> actors){
        this.actors = actors;
    }

    public String getMovieImage() {
        return movieImage;
    }

    public void setMovieImage(String movieImage){
        this.movieImage = movieImage;
    }
}