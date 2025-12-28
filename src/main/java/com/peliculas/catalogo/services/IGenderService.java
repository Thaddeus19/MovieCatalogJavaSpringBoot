package com.peliculas.catalogo.services;

import com.peliculas.catalogo.entities.Gender;
import java.util.List; 

public interface IGenderService {

    public void save(Gender gender);

    public Gender findById(Long id);

    public void deleteById(Long id);

    public List<Gender> findAll();

}