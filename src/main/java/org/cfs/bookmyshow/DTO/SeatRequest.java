package org.cfs.bookmyshow.DTO;


import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.cfs.bookmyshow.Enums.SeatType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatRequest {

    private String seatName;
    private String seatRow;
    private Integer seatCol;
    private SeatType seatType;
    private Long screenId;

}
