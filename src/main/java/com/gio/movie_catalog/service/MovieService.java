package com.gio.movie_catalog.service;

import com.gio.movie_catalog.dto.MovieDTO;
import com.gio.movie_catalog.exception.NotFoundException;
import com.gio.movie_catalog.mapper.MovieMapper;
import com.gio.movie_catalog.model.Movie;
import com.gio.movie_catalog.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepo;
    private final MovieMapper movieMapper;

    public MovieDTO saveMovie(MovieDTO movieDTO) {
        Movie movie = movieMapper.toEntity(movieDTO);

        Movie savedMovie = movieRepo.save(movie);

        return movieMapper.toDTO(savedMovie);
    }

    public List<MovieDTO> getAllMovies() {
        List<Movie> movieList = movieRepo.findAll();
        return movieMapper.toDTOList(movieList);
    }

    public MovieDTO findById(Integer id) {
        Movie movie = movieRepo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found"));

        return movieMapper.toDTO(movie);
    }

    public List<MovieDTO> searchByTitle(String title) {
        return movieMapper.toDTOList(movieRepo.findByTitleContainingIgnoreCase(title));
    }

    public List<MovieDTO> searchByDirector(String director) {
        return movieMapper.toDTOList(movieRepo.findByDirectorContainingIgnoreCase(director));
    }

    public List<MovieDTO> searchByReleaseYear(Integer releaseYear) {
        return movieMapper.toDTOList(movieRepo.findByReleaseYear(releaseYear));
    }

    public MovieDTO updateMovie(Integer id, MovieDTO movieDTO) {
        Movie existingMovie = movieRepo.findById(id).orElseThrow(() -> new NotFoundException("Movie not found."));

        existingMovie.setTitle(movieDTO.getTitle());
        existingMovie.setDirector(movieDTO.getDirector());
        existingMovie.setReleaseYear(movieDTO.getReleaseYear());
        existingMovie.setRate(movieDTO.getRate());

        Movie updatedMovie = movieRepo.save(existingMovie);
        return movieMapper.toDTO(updatedMovie);
    }

    public void deleteMovie(Integer id) {
        Movie movie = movieRepo.findById(id).orElseThrow(()-> new NotFoundException("Movie not found."));
        movieRepo.delete(movie);
    }

}
