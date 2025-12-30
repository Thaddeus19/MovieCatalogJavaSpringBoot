package com.peliculas.catalogo.mapper;

import java.util.List;

import com.peliculas.catalogo.dto.MovieForm;
import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.entities.Gender;
import com.peliculas.catalogo.entities.Movie;

public interface IMovieMapper {
    public MovieForm toForm(Movie movie);
    public Movie toEntity(MovieForm form, Gender gender, List<Actor> actors);
}
