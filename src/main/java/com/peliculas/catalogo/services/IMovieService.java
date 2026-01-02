package com.peliculas.catalogo.services;

import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.entities.Movie;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IMovieService {
    
    public void save(Movie movie);

    public Movie findById(Long id);

    public void deleteById(Long id);

    public List<Movie> findAll();

    public Page<Movie> findAll(Pageable pageable);

    public Movie findByIdWithActors(Long id);

    Map<Long, List<Actor>> findActorsByMovieIds(List<Long> movieIds);
}