package com.trustmarketplace.backend.controller;

import com.trustmarketplace.backend.model.Feedback;
import com.trustmarketplace.backend.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/user/{userId}/exchange/{exchangeId}")
    public Feedback create(
            @PathVariable Long userId,
            @PathVariable Long exchangeId,
            @RequestParam int rating,
            @RequestParam String comment) {
        return feedbackService.createFeedback(userId, exchangeId, rating, comment);
    }
}