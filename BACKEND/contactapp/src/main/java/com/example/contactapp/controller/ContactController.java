package com.example.contactapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.contactapp.entity.Contact;
import com.example.contactapp.repository.ContactRepository;

@CrossOrigin(origins = "*")  // Allow requests from any frontend
@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    // ✅ GET all contacts (Admin dashboard)
    @GetMapping
    public ResponseEntity<List<Contact>> getAllContacts() {
        List<Contact> contacts = contactRepository.findAll();
        return ResponseEntity.ok(contacts);
    }

    // ✅ POST new contact (Public form)
    @PostMapping
    public ResponseEntity<Contact> saveContact(@RequestBody Contact contact) {

        // Basic validation
        if (contact.getName() == null || contact.getEmail() == null || contact.getMessage() == null) {
            return ResponseEntity.badRequest().build();
        }

        Contact savedContact = contactRepository.save(contact);
        return ResponseEntity.ok(savedContact);
    }
}