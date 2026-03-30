package com.trustmarketplace.backend.repository;

import com.trustmarketplace.backend.model.Exchange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExchangeRepository extends JpaRepository<Exchange, Long> {
}