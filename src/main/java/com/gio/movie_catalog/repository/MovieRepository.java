package com.gio.movie_catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gio.movie_catalog.model.Movie;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    List<Movie> findByTitleContainingIgnoreCase(String title);
    List<Movie> findByDirectorContainingIgnoreCase(String director);
    List<Movie> findByReleaseYear(Integer releaseYear);
}
