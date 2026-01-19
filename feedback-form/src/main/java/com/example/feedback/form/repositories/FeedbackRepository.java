package com.example.feedback.form.repositories;

import com.example.feedback.form.entities.Feedback;
import com.example.feedback.form.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByUserId(long userId);
    boolean existsByUserId(long userId);
}
