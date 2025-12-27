package com.peliculas.catalogo.services;

import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.services.IActorService;
import org.springframework.stereotype.Service;
import com.peliculas.catalogo.dao.IActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class ActorService implements IActorService {

    @Autowired
    private IActorRepository actorRepository;
    
    @Override
    public List<Actor> findAll(){
        return (List<Actor>) actorRepository.findAll();
    }

    @Override
    public List<Actor> findAllById(List<Long> ids){
        return (List<Actor>) actorRepository.findAllById(ids);
    }
}