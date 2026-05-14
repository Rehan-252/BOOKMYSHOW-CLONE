package org.cfs.bookmyshow.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    private String userName;
    private String userEmail;
    private String userPassword;
    private String UserPhoneNumber;

}
