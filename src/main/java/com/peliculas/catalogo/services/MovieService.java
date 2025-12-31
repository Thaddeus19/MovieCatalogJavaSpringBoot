package com.peliculas.catalogo.services;

import org.springframework.stereotype.Service;
import com.peliculas.catalogo.entities.Movie;
import com.peliculas.catalogo.dao.IMovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class MovieService implements IMovieService {

    @Autowired
    private IMovieRepository movieRepository;

    @Override
    public void save(Movie movie){
        movieRepository.save(movie);
    }

    @Override
    public Movie findById(Long id){
        return movieRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id){
        movieRepository.deleteById(id);
    }

    @Override
    public List<Movie> findAll(){
        return (List<Movie>) movieRepository.findAll();
    }

    @Override
    public List<Movie> findAllWithActors(){
        return movieRepository.findAllWithActors();
    }

    public Movie findByIdWithActors(Long id) {
        return movieRepository.findByIdWithActors(id)
            .orElseThrow(() -> new RuntimeException("Movie not found"));
    }

}