package com.gio.movie_catalog.mapper;

import com.gio.movie_catalog.dto.MovieDTO;
import com.gio.movie_catalog.model.Movie;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    MovieDTO toDTO (Movie movie);
    Movie toEntity(MovieDTO movieDTO);

    List<MovieDTO> toDTOList(List<Movie> movieList);
}
