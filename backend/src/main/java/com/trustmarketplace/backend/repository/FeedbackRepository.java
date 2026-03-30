package com.trustmarketplace.backend.repository;

import com.trustmarketplace.backend.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}