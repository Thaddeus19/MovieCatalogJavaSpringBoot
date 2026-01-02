package com.peliculas.catalogo.services;

import org.springframework.stereotype.Service;

import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.entities.Movie;
import com.peliculas.catalogo.dao.IActorRepository;
import com.peliculas.catalogo.dao.IMovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MovieService implements IMovieService {

    @Autowired
    private IMovieRepository movieRepository;
    @Autowired
    private IActorRepository actorRepository;

    @Override
    public void save(Movie movie) {
        movieRepository.save(movie);
    }

    @Override
    public Movie findById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        movieRepository.deleteById(id);
    }

    @Override
    public List<Movie> findAll() {
        return (List<Movie>) movieRepository.findAll();
    }

    public Movie findByIdWithActors(Long id) {
        return movieRepository.findByIdWithActors(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    public Page<Movie> findAll(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    @Override
    public Map<Long, List<Actor>> findActorsByMovieIds(List<Long> movieIds) {

        if (movieIds == null || movieIds.isEmpty()) {
            return Map.of();
        }

        List<Object[]> rows = actorRepository.findActorsByMovieIds(movieIds);

        Map<Long, List<Actor>> result = new HashMap<>();

        for (Object[] row : rows) {
            Long movieId = (Long) row[0];
            Actor actor = (Actor) row[1];

            result.computeIfAbsent(movieId, k -> new ArrayList<>())
                    .add(actor);
        }

        return result;
    }
}