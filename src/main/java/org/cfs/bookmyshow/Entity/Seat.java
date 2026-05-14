package org.cfs.bookmyshow.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.cfs.bookmyshow.Enums.SeatType;

@Entity
@Table(name = "seats")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seatNumber;

    @Column
    private String seatsRow;

    @Column
    private Integer seatsColumn;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;

    @ManyToOne
    @JoinColumn(name = "screen_id", nullable = false)
    private Screen screen;

}
