package org.cfs.bookmyshow.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "theaters")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String theaterName;

    private String theaterAddress;

    @ManyToOne
    @JoinColumn(name = "city_id",nullable = false)
    private City city;
}
