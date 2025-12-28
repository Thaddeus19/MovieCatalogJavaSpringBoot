package com.peliculas.catalogo.services;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.peliculas.catalogo.dao.IGenderRepository;
import com.peliculas.catalogo.entities.Gender;
import java.util.List;

@Service
public class GenderService implements IGenderService {

    @Autowired
    private IGenderRepository genderRepository;

    @Override
    public void save(Gender gender){
        genderRepository.save(gender);
    }

    @Override
    public Gender findById(Long id){
        //El orElse es para manejar el caso en que no se encuentre el ID
        return genderRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id){
        genderRepository.deleteById(id);
    }

    @Override
    public List<Gender> findAll(){
        return (List<Gender>) genderRepository.findAll();
    }

}
