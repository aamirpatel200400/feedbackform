package com.example.feedback.form.entities;

import com.example.feedback.form.enums.Roles;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    private String username;

    private String password;

    private String email;

    @Enumerated(value = EnumType.STRING)
    private Roles roles;

    @OneToOne(mappedBy = "users")
    private Feedback feedback;
}
