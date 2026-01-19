package com.example.feedback.form.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter @Setter
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long feedbackId;

    private String feedback;

    @OneToOne
    @JoinColumn(name = "userId")
    private Users users;

    @CreationTimestamp
    private LocalDate createdAt;
}
