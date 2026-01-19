package com.example.feedback.form.services;

import com.example.feedback.form.dto.LoginDTO;
import com.example.feedback.form.dto.UserResponseDTO;
import com.example.feedback.form.entities.Users;
import com.example.feedback.form.enums.Roles;
import com.example.feedback.form.exceptions.InvalidCredentialsException;
import com.example.feedback.form.exceptions.UserAlreadyExistsException;
import com.example.feedback.form.exceptions.UserDoesntExistException;
import com.example.feedback.form.exceptions.UsernameTakenException;
import com.example.feedback.form.repositories.FeedbackRepository;
import com.example.feedback.form.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public UserRepository userRepository;
    public FeedbackRepository feedbackRepository;

    public UserService(UserRepository userRepository, FeedbackRepository feedbackRepository){
        this.userRepository=userRepository;
        this.feedbackRepository=feedbackRepository;
    }

    public ResponseEntity<String> registerUser(Users users){
        if(userRepository.existsByUsername(users.getUsername()))throw new UsernameTakenException("The Username is already Taken!");
        if(userRepository.existsByEmail(users.getEmail()))throw new UserAlreadyExistsException("A user with this email already exists!");
        users.setRoles(Roles.ROLE_USER);
        userRepository.save(users);

        return ResponseEntity.ok("User Registered Successfully!");
    }

    public ResponseEntity<UserResponseDTO> loginUser(LoginDTO loginDTO){
        Users user=userRepository.findByUsername(loginDTO.getUsername()).orElseThrow(()->new UserDoesntExistException("User with this username doesn't exist!"));
        if(loginDTO.getUsername().equals(user.getUsername())&&loginDTO.getPassword().equals(user.getPassword())){
            UserResponseDTO responseDTO=new UserResponseDTO(
                    user.getUserId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRoles(),
                    user.getFeedback()
            );
            return ResponseEntity.ok(responseDTO);
        }else {
            throw new InvalidCredentialsException("Invalid username or password!");
        }
    }
}
