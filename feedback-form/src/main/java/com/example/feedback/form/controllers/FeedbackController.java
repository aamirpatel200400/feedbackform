package com.example.feedback.form.controllers;

import com.example.feedback.form.dto.UpdateFeedbackDTO;
import com.example.feedback.form.entities.Feedback;
import com.example.feedback.form.services.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    public FeedbackService feedbackService;

    @PostMapping("/addFeedback")
    public ResponseEntity<String> addFeedback(Feedback feedback){
        return feedbackService.addFeedback(feedback);
    }

    @GetMapping("/getFeedback/{id}")
    public Feedback getFeedback(@PathVariable long id){
        return feedbackService.getFeedback(id);
    }

    @PatchMapping("/updateFeedback/{feedbackId}")
    public ResponseEntity<String> updateFeedback(UpdateFeedbackDTO updateFeedbackDTO, @PathVariable long feedbackId){
        return feedbackService.updateFeedback(updateFeedbackDTO,feedbackId);
    }

    @DeleteMapping("/deleteFeedback/{feedbackId}")
    public ResponseEntity<String> deleteFeedback(@PathVariable long feedbackId){
        return feedbackService.DeleteFeedback(feedbackId);
    }
}
