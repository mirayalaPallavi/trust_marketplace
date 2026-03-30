package com.trustmarketplace.backend.service;

import com.trustmarketplace.backend.model.Exchange;
import com.trustmarketplace.backend.model.Listing;
import com.trustmarketplace.backend.model.User;
import com.trustmarketplace.backend.repository.ExchangeRepository;
import com.trustmarketplace.backend.repository.ListingRepository;
import com.trustmarketplace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExchangeService {

    @Autowired
    private ExchangeRepository exchangeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ListingRepository listingRepository;

    // CREATE EXCHANGE REQUEST
    public Exchange createExchange(Long userId, Long listingId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        Exchange exchange = new Exchange();
        exchange.setRequester(user);
        exchange.setListing(listing);
        exchange.setStatus("PENDING");

        return exchangeRepository.save(exchange);
    }

    // GET ALL
    public List<Exchange> getAll() {
        return exchangeRepository.findAll();
    }

    // UPDATE STATUS
    public Exchange updateStatus(Long id, String status) {
        Exchange exchange = exchangeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exchange not found"));

        exchange.setStatus(status);
        return exchangeRepository.save(exchange);
    }
}