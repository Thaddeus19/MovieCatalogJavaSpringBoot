package com.peliculas.catalogo.dto;

import java.time.LocalDate;
import java.util.List;

public class MovieForm {
    
    private Long id;
    private String tittle;
    private LocalDate releaseDate;
    private Long gender;
    private List<Long> actorIds;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTittle() {
		return tittle;
	}
	public void setTittle(String tittle) {
		this.tittle = tittle;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}
	public Long getGender() {
		return gender;
	}
	public void setGender(Long gender) {
		this.gender = gender;
	}
	public List<Long> getActorIds() {
		return actorIds;
	}
	public void setActorIds(List<Long> actorIds) {
		this.actorIds = actorIds;
	}  
}
