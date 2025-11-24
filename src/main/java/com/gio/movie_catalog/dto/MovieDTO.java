package com.gio.movie_catalog.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieDTO {

    @NotEmpty
    private String title;

    private Integer id;

    @NotEmpty
    private String director;

    @NotNull
    @Min(value = 1878, message = "Year must be later than 1878")
    @Max(value = 2025, message = "Year must be earlier than 2025.")
    private Integer releaseYear;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double rate;
}
