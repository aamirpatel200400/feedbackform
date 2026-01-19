package com.example.feedback.form.dto;

import com.example.feedback.form.entities.Users;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class AddFeedbackDTO {
    private String feedback;
    private Users user;
}
