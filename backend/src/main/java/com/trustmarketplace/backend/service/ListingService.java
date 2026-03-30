package com.trustmarketplace.backend.service;

import com.trustmarketplace.backend.model.Listing;
import com.trustmarketplace.backend.model.User;
import com.trustmarketplace.backend.repository.ListingRepository;
import com.trustmarketplace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListingService {

    @Autowired
    private ListingRepository listingRepository;

    @Autowired
    private UserRepository userRepository;

    // CREATE WITH USER
    public Listing createListing(Long userId, Listing listing) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        listing.setUser(user);

        return listingRepository.save(listing);
    }

    // READ
    public List<Listing> getAllListings() {
        return listingRepository.findAll();
    }

    // UPDATE
    public Listing updateListing(Long id, Listing updatedListing) {
        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setTitle(updatedListing.getTitle());
        listing.setDescription(updatedListing.getDescription());
        listing.setType(updatedListing.getType());

        return listingRepository.save(listing);
    }

    // DELETE
    public void deleteListing(Long id) {
        listingRepository.deleteById(id);
    }
}