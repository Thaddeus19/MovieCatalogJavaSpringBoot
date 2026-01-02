package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Actor;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface IActorRepository extends CrudRepository<Actor, Long> {

    @Query("""
                SELECT m.id, a
                FROM Movie m
                JOIN m.actors a
                WHERE m.id IN :movieIds
            """)
    List<Object[]> findActorsByMovieIds(@Param("movieIds") List<Long> movieIds);
}