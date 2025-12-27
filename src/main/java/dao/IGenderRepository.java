package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Gender;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface IGenderRepository extends CrudRepository<Gender, Long> {
}