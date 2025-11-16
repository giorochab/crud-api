package com.gio.movie_catalog.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movies")
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class Movie {

    private String title;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String director;
    private Integer releaseYear;
    private Double rate;

    @Builder
    public Movie(String title, String director, Integer releaseYear, Double rate) {
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.rate = rate;
    }
}
