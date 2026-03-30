package com.trustmarketplace.backend.controller;

import com.trustmarketplace.backend.model.Listing;
import com.trustmarketplace.backend.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
public class ListingController {

    @Autowired
    private ListingService listingService;

    // CREATE WITH USER ID
    @PostMapping("/user/{userId}")
    public Listing create(@PathVariable Long userId, @RequestBody Listing listing) {
        return listingService.createListing(userId, listing);
    }

    // READ
    @GetMapping
    public List<Listing> getAll() {
        return listingService.getAllListings();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Listing update(@PathVariable Long id, @RequestBody Listing listing) {
        return listingService.updateListing(id, listing);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        listingService.deleteListing(id);
        return "Deleted successfully";
    }
}