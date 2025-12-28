package com.peliculas.catalogo.controllers;

import com.peliculas.catalogo.entities.Movie;
import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.services.IMovieService;
import com.peliculas.catalogo.services.IGenderService;
import com.peliculas.catalogo.services.IActorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

@Controller
public class MovieController {

    private IMovieService movieService;
    private IGenderService genderService;
    private IActorService actorService;

    public MovieController(IMovieService movieService, IGenderService genderService, IActorService actorService){
        this.movieService = movieService;
        this.genderService = genderService;
        this.actorService = actorService;
    }  

    @GetMapping(path={"/","/home","/index"})
    public String home(Model model) {
        model.addAttribute("moviesList", movieService.findAllWithActors());
        return "home";
    }

    @GetMapping("/movies")
    public String createMovie(Model model) {
        Movie movie = new Movie();
        model.addAttribute("tittle", "Create New Movie");
        model.addAttribute("movie", movie);
        model.addAttribute("genders", genderService.findAll());
        model.addAttribute("actors", actorService.findAll());
        return "createMovie";
    }

    @GetMapping("/movies/{id}")
    public String editMovie(@PathVariable(name="id") Long id, Model model) {
        Movie movie = movieService.findById(id);
        model.addAttribute("tittle", "Edit Movie");
        model.addAttribute("movie", movie);
        model.addAttribute("genders", genderService.findAll());
        model.addAttribute("actors", actorService.findAll());
        return "createMovie";
    }

    @PostMapping("/movies")
    public String save(@Valid @ModelAttribute("movie") Movie movie,BindingResult br, @ModelAttribute(name = "ids") String ids, Model model) {

        if(br.hasErrors()){
            model.addAttribute("genders", genderService.findAll());
            model.addAttribute("actors", actorService.findAll());
            return "createMovie";
        }

        List<Long> actorIds = Arrays.stream(ids.split(",")).map(Long::parseLong).collect(Collectors.toList());
        List<Actor> actors = actorService.findAllById(actorIds);
        movie.setActors(actors);
       
        movieService.save(movie);

        return "redirect:/home";
    }
}