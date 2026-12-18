package com.Game.Genre.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Game {
    @NotBlank()
    private int id;

    @Size(min = 5, max = 15)
    private String title;

    //- Genre utiliza @OneToMany, porque un género puede tener muchos juegos.
    //- Game utiliza @ManyToOne, porque muchos juegos pueden pertenecer al mismo género.

    @ManyToOne
    private Genre genre;

    public Game(int id, String title, Genre genre){
        this.id = id;
        this.title = title;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
