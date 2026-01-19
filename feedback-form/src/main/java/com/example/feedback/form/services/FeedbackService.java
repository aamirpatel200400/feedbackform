package com.example.feedback.form.services;

import com.example.feedback.form.dto.UpdateFeedbackDTO;
import com.example.feedback.form.entities.Feedback;
import com.example.feedback.form.exceptions.FeedbackAlreadySubmittedException;
import com.example.feedback.form.exceptions.FeedbackNotFoundException;
import com.example.feedback.form.repositories.FeedbackRepository;
import com.example.feedback.form.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {
    public FeedbackRepository feedbackRepository;
    public UserRepository userRepository;

    public FeedbackService(FeedbackRepository feedbackRepository, UserRepository userRepository){
        this.feedbackRepository=feedbackRepository;
        this.userRepository=userRepository;
    }

    public ResponseEntity<String> addFeedback(Feedback feedback){
        if(!feedbackRepository.existsByUserId(feedback.getUsers().getUserId())){
            feedbackRepository.save(feedback);
            return ResponseEntity.ok("feedback has been submitted!");
        }else{
            throw new FeedbackAlreadySubmittedException("Feedback already submitted you can edit the feedback!");
        }
    }

    public Feedback getFeedback(long userId){
        return feedbackRepository.findByUserId(userId).orElseThrow(()->new FeedbackNotFoundException("Feedback Not Found!"));
    }

    public List<Feedback> getAllFeedback(){
        return feedbackRepository.findAll();
    }

    public ResponseEntity<String> updateFeedback(UpdateFeedbackDTO updateDTO, long userId){
        Feedback feedback=feedbackRepository.findByUserId(userId).orElseThrow(()->new FeedbackNotFoundException("Feedback Not Found!"));
        if(updateDTO.getFeedback()!=null){
            feedback.setFeedback(updateDTO.getFeedback());
            feedbackRepository.save(feedback);
            return ResponseEntity.ok("Feedback Updated Successfully!");
        }else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error occured during the update!");
        }
    }

    @Transactional
    public ResponseEntity<String> DeleteFeedback(long feedbackId){
        if(!feedbackRepository.existsById(feedbackId))return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Feedback doesnt exist!");
        feedbackRepository.deleteById(feedbackId);
        return ResponseEntity.ok("FeedbackDeleted");
    }
}
