package com.peliculas.catalogo.services;

import com.peliculas.catalogo.entities.Movie;
import java.util.List;

public interface IMovieService {
    
    public void save(Movie movie);

    public Movie findById(Long id);

    public void deleteById(Long id);

    public List<Movie> findAll();

    public List<Movie> findAllWithActors();

    public Movie findByIdWithActors(Long id);
}