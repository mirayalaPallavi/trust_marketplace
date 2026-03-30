package com.trustmarketplace.backend.controller;

import com.trustmarketplace.backend.model.Exchange;
import com.trustmarketplace.backend.service.ExchangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exchanges")
public class ExchangeController {

    @Autowired
    private ExchangeService exchangeService;

    // CREATE REQUEST
    @PostMapping("/user/{userId}/listing/{listingId}")
    public Exchange create(@PathVariable Long userId, @PathVariable Long listingId) {
        return exchangeService.createExchange(userId, listingId);
    }

    // GET ALL
    @GetMapping
    public List<Exchange> getAll() {
        return exchangeService.getAll();
    }

    // UPDATE STATUS
    @PutMapping("/{id}")
    public Exchange update(@PathVariable Long id, @RequestParam String status) {
        return exchangeService.updateStatus(id, status);
    }
}