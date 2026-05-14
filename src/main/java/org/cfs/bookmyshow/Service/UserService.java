package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.LoginRequest;
import org.cfs.bookmyshow.DTO.UserRequest;
import org.cfs.bookmyshow.Entity.User;
import org.cfs.bookmyshow.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(UserRequest request){
        if(userRepository.existsByUserEmail(request.getUserEmail())){
            throw new RuntimeException("Email Already Exist" + request.getUserEmail());
        }

        User user = User.builder()
                .userName(request.getUserName())
                .userEmail(request.getUserEmail())
                .userPassword(request.getUserPassword())
                .userPhoneNumber(request.getUserPhoneNumber())
                .build();

        return userRepository.save(user);
    }

    public User login(LoginRequest request){
        User user = userRepository.findByUserEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("Email Not Found"));

        if(!user.getUserPassword().equals(request.getPassword())){
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Not Found" + id));
    }

}
