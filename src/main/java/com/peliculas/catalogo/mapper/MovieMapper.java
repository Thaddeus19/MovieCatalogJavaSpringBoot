package com.peliculas.catalogo.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.peliculas.catalogo.dto.MovieForm;
import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.entities.Gender;
import com.peliculas.catalogo.entities.Movie;

@Component
public class MovieMapper implements IMovieMapper {

    @Override
    public MovieForm toForm(Movie movie) {
        MovieForm form = new MovieForm();
        form.setId(movie.getId());
        form.setTittle(movie.getTittle());
        form.setReleaseDate(movie.getReleaseDate());
        form.setGender(movie.getGender().getId());
        form.setActorIds(
                movie.getActors().stream().map(Actor::getId).toList());
        return form;
    }

    @Override
    public Movie toEntity(MovieForm form, Gender gender, List<Actor> actors) {
        Movie movie = new Movie();
        movie.setId(form.getId());
        movie.setTittle(form.getTittle());
        movie.setReleaseDate(form.getReleaseDate());
        movie.setGender(gender);
        movie.setActors(actors);
        return movie;
    }
}
