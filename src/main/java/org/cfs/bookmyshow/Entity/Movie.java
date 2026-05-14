package org.cfs.bookmyshow.Entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "movies")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String movieTitle;
    private String movieDescription;
    private String movieGenre;
    private String movieLanguage;
    private Integer movieDurationInMinutes;
    private Double movieRating;
    private LocalDate movieReleaseDate;
    private String moviePosterUrl;


}
