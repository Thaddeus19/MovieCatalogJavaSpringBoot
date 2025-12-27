package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Movie;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface IMovieRepository extends CrudRepository<Movie, Long> {
}