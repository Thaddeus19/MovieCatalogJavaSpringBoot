package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Movie;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface IMovieRepository extends CrudRepository<Movie, Long> {
    
    @Query("select distinct m from Movie m left join fetch m.actors")
    List<Movie> findAllWithActors();
}