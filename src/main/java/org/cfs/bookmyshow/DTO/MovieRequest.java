package org.cfs.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequest {

    private Long id;
    private String title;
    private String description;
    private String genre;
    private String language;
    private Integer durationInMinutes;
    private Double rating;
    private LocalDate releaseDate;
    private String posterUrl;

}
