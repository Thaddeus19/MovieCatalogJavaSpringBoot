package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Movie;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface IMovieRepository extends CrudRepository<Movie, Long> {
    
    @Query("SELECT distinct m FROM Movie m LEFT JOIN FETCH m.actors")
    List<Movie> findAllWithActors();

    @Query("""
        SELECT m FROM Movie m
        LEFT JOIN FETCH m.actors
        WHERE m.id = :id
    """)
    Optional<Movie> findByIdWithActors(@Param("id") Long id);
}