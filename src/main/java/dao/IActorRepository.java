package com.peliculas.catalogo.dao;

import com.peliculas.catalogo.entities.Actor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface IActorRepository extends CrudRepository<Actor, Long> {
}