package com.trustmarketplace.backend.repository;

import com.trustmarketplace.backend.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListingRepository extends JpaRepository<Listing, Long> {
}