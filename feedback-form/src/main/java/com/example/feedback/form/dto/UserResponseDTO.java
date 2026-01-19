package com.example.feedback.form.dto;

import com.example.feedback.form.entities.Feedback;
import com.example.feedback.form.enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class UserResponseDTO {
    private long userId;
    private String username;
    private String email;
    private Roles Role;
    private Feedback feedback;
}
