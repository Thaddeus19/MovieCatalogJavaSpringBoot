package com.peliculas.catalogo.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import com.peliculas.catalogo.services.IGenderService;
import com.peliculas.catalogo.entities.Gender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class GenderController {

    private IGenderService genderService;

    public GenderController(IGenderService genderService){
        this.genderService = genderService;
    }

    @PostMapping("/genders")
    public Long save(@RequestParam String genderName){
        Gender gender = new Gender();
        gender.setName(genderName);

        genderService.save(gender);

        return gender.getId();
    }

    @GetMapping("/genders/{id}")
    public String findById(@PathVariable(name = "id", required= true) Long id) {
        return genderService.findById(id).getName();
    }

}   