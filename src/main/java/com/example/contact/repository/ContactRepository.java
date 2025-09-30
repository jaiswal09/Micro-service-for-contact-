package com.example.contact.repository;

import com.example.contact.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository Layer: Handles data access operations for the Contact entity.
 */
@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    // Custom method to search for contacts by name (optional)
    List<Contact> findByNameContainingIgnoreCase(String namePart);
}