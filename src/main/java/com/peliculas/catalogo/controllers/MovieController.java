package com.peliculas.catalogo.controllers;

import com.peliculas.catalogo.entities.Movie;
import com.peliculas.catalogo.mapper.IMovieMapper;
import com.peliculas.catalogo.dto.MovieForm;
import com.peliculas.catalogo.entities.Actor;
import com.peliculas.catalogo.entities.Gender;
import com.peliculas.catalogo.services.IMovieService;
import com.peliculas.catalogo.services.IUploadFileService;
import com.peliculas.catalogo.services.IGenderService;
import com.peliculas.catalogo.services.IActorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.io.IOException;

@Controller
public class MovieController {

    private IMovieService movieService;
    private IGenderService genderService;
    private IActorService actorService;
    private IUploadFileService uploadService;
    private IMovieMapper movieMapper;

    public MovieController(IMovieService movieService, IGenderService genderService, IActorService actorService,
            IUploadFileService uploadService, IMovieMapper movieMapper) {
        this.movieService = movieService;
        this.genderService = genderService;
        this.actorService = actorService;
        this.uploadService = uploadService;
        this.movieMapper = movieMapper;
    }

    @GetMapping(path = { "/", "/home", "/index" })
    public String home(Model model) {
        model.addAttribute("moviesList", movieService.findAllWithActors());
        return "home";
    }

    @GetMapping("/movies")
    public String createMovie(Model model) {

        model.addAttribute("tittle", "Create New Movie");
        model.addAttribute("movie", new MovieForm());
        model.addAttribute("genders", genderService.findAll());
        model.addAttribute("actors", actorService.findAll());
        return "createMovie";
    }

    @GetMapping("/movies/{id}")
    public String editMovie(@PathVariable() Long id, Model model) {
        Movie movie = movieService.findByIdWithActors(id);

        MovieForm form = movieMapper.toForm(movie);
        model.addAttribute("tittle", "Edit Movie");
        model.addAttribute("movie", form);
        model.addAttribute("actors", actorService.findAll());
        model.addAttribute("genders", genderService.findAll());
        return "createMovie";
    }

    @PostMapping("/movies")
    public String save(@Valid @ModelAttribute("movie") MovieForm form, BindingResult br, Model model,
            @RequestParam("file") MultipartFile movieImage) {

        if (br.hasErrors()) {
            model.addAttribute("genders", genderService.findAll());
            model.addAttribute("actors", actorService.findAll());
            return "createMovie";
        }

        Gender gender = genderService.findById(form.getGender());
        List<Long> actorIds = form.getActorIds() == null ? List.of() : form.getActorIds();
        List<Actor> actors = actorService.findAllById(actorIds);

        Movie movie;

        if (form.getId() != null) {
            Movie current = movieService.findById(form.getId());
            movie = movieMapper.toEntity(form, gender, actors);

            // If releaseDate is null, keep the previous one.
            if (movie.getReleaseDate() == null) {
                movie.setReleaseDate(current.getReleaseDate());
            }

            // If no image was uploaded, keep the previous one (or fallback).
            if (movieImage == null || movieImage.isEmpty()) {
                movie.setMovieImage(current.getMovieImage() == null ? "movie.jpg" : current.getMovieImage());
            }
        } else {
            movie = movieMapper.toEntity(form, gender, actors);
        }

        if (movieImage == null || !movieImage.isEmpty()) {

            Optional.ofNullable(movieImage)
                    .filter(file -> !file.isEmpty())
                    .ifPresent(file -> {
                        String extension = getFileExtension(file.getOriginalFilename());
                        String fileName = form.getTittle() + extension;

                        movie.setMovieImage(fileName);

                        try {
                            uploadService.save(fileName, file.getInputStream());
                        } catch (IOException e) {
                            throw new RuntimeException("Error saving movie image", e);
                        }
                    });
        } else if (movie.getMovieImage() == null) {
            movie.setMovieImage("movie.jpg");
        }

        movieService.save(movie);

        return "redirect:/home";
    }

    @GetMapping("/list")
    public String movieList(Model model) {
        model.addAttribute("tittle", "Movie List");

        List<Movie> movies = movieService.findAll();
        model.addAttribute("moviesList", movies);

        return "movieList";
    }

    private String getFileExtension(String file) {
        return file.substring(file.lastIndexOf("."));
    }

}