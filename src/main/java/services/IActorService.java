package com.peliculas.catalogo.services;

import com.peliculas.catalogo.entities.Actor;
import java.util.List;

public interface IActorService {
    /* public void save(Actor actor); */

    /* public Actor findById(Long id); */

    /* public void deleteById(Long id); */

    public List<Actor> findAll();

    public List<Actor> findAllById(List<Long> ids);
}