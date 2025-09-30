package com.example.contact.service;

import com.example.contact.model.Contact;
import com.example.contact.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service Layer: Contains the business logic for managing Contact records.
 * This version is simplified to remove the cross-service call (WebClient) 
 * since the Student Service does not provide the required phone data.
 */
@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    // CREATE (Save/Update)
    public Contact saveContact(Contact contact) {
        // Saves the contact object exactly as received from the Controller/Frontend
        return contactRepository.save(contact);
    }

    // READ
    public Optional<Contact> getContactById(Long id) {
        return contactRepository.findById(id);
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    // UPDATE
    public Contact updateContact(Long id, Contact contactDetails) {
        Optional<Contact> contactOptional = contactRepository.findById(id);

        if (contactOptional.isPresent()) {
            Contact contact = contactOptional.get();
            contact.setName(contactDetails.getName());
            contact.setEmail(contactDetails.getEmail());
            contact.setPhone(contactDetails.getPhone());
            return contactRepository.save(contact);
        }
        return null;
    }

    // DELETE
    public boolean deleteContact(Long id) {
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
            return true;
        }
        return false;
    }
}