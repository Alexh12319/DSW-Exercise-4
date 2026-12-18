package com.Game.Genre.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import javax.sound.midi.Track;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Genre {

    private int id;

    private String title;

    @OneToMany(mappedBy = "Genre",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Game> games;


    public Genre(int id, String title, List<Game> games){
        this.id = id;
        this.title = title;
        this.games = new ArrayList<Game>();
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

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }
}
