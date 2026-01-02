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

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
/* import org.slf4j.Logger;
import org.slf4j.LoggerFactory; */
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;

@Controller
public class MovieController {

    private IMovieService movieService;
    private IGenderService genderService;
    private IActorService actorService;
    private IUploadFileService uploadService;
    private IMovieMapper movieMapper;
    // private static final Logger log =
    // LoggerFactory.getLogger(MovieController.class);

    public MovieController(IMovieService movieService, IGenderService genderService, IActorService actorService,
            IUploadFileService uploadService, IMovieMapper movieMapper) {
        this.movieService = movieService;
        this.genderService = genderService;
        this.actorService = actorService;
        this.uploadService = uploadService;
        this.movieMapper = movieMapper;
    }

    @GetMapping(path = { "/", "/home", "/index" })
    public String home(Model model, @RequestParam(name = "page", required = false, defaultValue = "0") Integer page) {

        PageRequest pageRequest = PageRequest.of(page, 6);
        Page<Movie> movies = movieService.findAll(pageRequest);

        Map<Long, List<Actor>> actorsByMovie = movieService.findActorsByMovieIds(
                movies.getContent()
                        .stream()
                        .map(Movie::getId)
                        .toList());

        model.addAttribute("moviesList", movies.getContent());
        model.addAttribute("actorsByMovie", actorsByMovie);
        
        List<Integer> pages;
        if (movies.getTotalPages() > 0) {
            pages = (List<Integer>) IntStream.rangeClosed(1, movies.getTotalPages()).boxed().toList();
            model.addAttribute("pages", pages);
        }

        model.addAttribute("currentPage", page + 1);
        model.addAttribute("tittle", "Movie Catalog");
        
        return "home";
    }

    @GetMapping("/movies")
    public String createMovie(Model model) {

        MovieForm form = new MovieForm();
        form.setActorIds(new ArrayList<>());

        model.addAttribute("tittle", "Create New Movie");
        model.addAttribute("movie", form);

        model.addAttribute("genders", genderService.findAll());
        model.addAttribute("actors", actorService.findAll());
        return "createMovie";
    }

    @GetMapping("/movies/{id}")
    public String editMovie(@PathVariable() Long id, Model model) {
        Movie movie = movieService.findByIdWithActors(id);

        MovieForm form = movieMapper.toForm(movie);
        form.setMovieImage(movie.getMovieImage());

        model.addAttribute("tittle", "Edit Movie");
        model.addAttribute("movie", form);
        model.addAttribute("actors", actorService.findAll());
        model.addAttribute("genders", genderService.findAll());

        return "createMovie";
    }

    @PostMapping("/movies")
    public String save(
            @Valid @ModelAttribute("movie") MovieForm form,
            BindingResult br,
            Model model,
            @RequestParam(value = "file", required = false) MultipartFile movieImage) {

        if (br.hasErrors()) {
            model.addAttribute("genders", genderService.findAll());
            model.addAttribute("actors", actorService.findAll());
            return "createMovie";
        }

        Gender gender = genderService.findById(form.getGender());
        List<Long> actorIds = form.getActorIds() == null ? List.of() : form.getActorIds();
        List<Actor> actors = actorService.findAllById(actorIds);

        Movie movie;

        // Edit
        /*
         * The MovieMapper is not used here because it creates a NEW ENTITY, and in
         * editing this breaks JPA invariants (such as releaseDate not being null).
         * 
         * In editing, you should not create a new entity; you should modify the
         * existing one.
         */
        if (form.getId() != null) {
            movie = movieService.findById(form.getId());

            movie.setTittle(form.getTittle());
            movie.setGender(gender);
            movie.setActors(actors);

            // Keep releaseDate if it is null
            if (form.getReleaseDate() != null) {
                movie.setReleaseDate(form.getReleaseDate());
            }

            // ✅ Create
        } else {
            movie = movieMapper.toEntity(form, gender, actors);
        }

        Optional.ofNullable(movieImage)
                .filter(file -> !file.isEmpty())
                .ifPresent(file -> {
                    try {
                        String fileName = form.getTittle() + getFileExtension(file.getOriginalFilename());
                        movie.setMovieImage(fileName);
                        uploadService.save(fileName, file.getInputStream());
                    } catch (Exception e) {
                        throw new RuntimeException("Error saving movie image", e);
                    }
                });

        // image fallback
        if (movie.getMovieImage() == null) {
            movie.setMovieImage(
                    form.getMovieImage() != null ? form.getMovieImage() : "movie.jpg");
        }

        movieService.save(movie);
        return "redirect:/home";
    }

    @GetMapping("/list")
    public String movieList(Model model, @RequestParam(required = false) String mssg,
            @RequestParam(required = false) String mssgType) {
        model.addAttribute("tittle", "Movie List");

        List<Movie> movies = movieService.findAll();
        model.addAttribute("moviesList", movies);

        if (!"".equals(mssg) && !"".equals(mssgType)) {
            model.addAttribute("mssg", mssg);
            model.addAttribute("mssgType", mssgType);
        }

        return "movieList";
    }

    @GetMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable() Long id, Model model, RedirectAttributes redirectAttr) {
        movieService.deleteById(id);
        redirectAttr.addAttribute("mssg", "The film was removed successfully");
        redirectAttr.addAttribute("mssgType", "success");

        return "redirect:/list";
    }

    private String getFileExtension(String file) {
        return file.substring(file.lastIndexOf("."));
    }

}