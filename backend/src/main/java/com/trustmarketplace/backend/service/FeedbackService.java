package com.trustmarketplace.backend.service;

import com.trustmarketplace.backend.model.Exchange;
import com.trustmarketplace.backend.model.Feedback;
import com.trustmarketplace.backend.model.User;
import com.trustmarketplace.backend.repository.ExchangeRepository;
import com.trustmarketplace.backend.repository.FeedbackRepository;
import com.trustmarketplace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExchangeRepository exchangeRepository;

    // CREATE FEEDBACK + UPDATE TRUST SCORE
    public Feedback createFeedback(Long userId, Long exchangeId, int rating, String comment) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Exchange exchange = exchangeRepository.findById(exchangeId)
                .orElseThrow(() -> new RuntimeException("Exchange not found"));

        Feedback feedback = new Feedback();
        feedback.setUser(user);
        feedback.setExchange(exchange);
        feedback.setRating(rating);
        feedback.setComment(comment);

        // 🔥 TRUST SCORE LOGIC
        double newScore = user.getTrustScore() + rating;
        user.setTrustScore(newScore);

        userRepository.save(user);

        return feedbackRepository.save(feedback);
    }
}