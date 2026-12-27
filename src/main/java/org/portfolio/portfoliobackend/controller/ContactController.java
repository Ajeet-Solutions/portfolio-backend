package org.portfolio.portfoliobackend.controller;

import org.portfolio.portfoliobackend.dto.ContactRequest;
import org.portfolio.portfoliobackend.model.ContactMessage;
import org.portfolio.portfoliobackend.repository.ContactRepository;
import org.portfolio.portfoliobackend.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/portfolio")
public class ContactController {

    @Autowired private ContactRepository contactRepository;
    @Autowired private EmailService emailService;

    @PostMapping("/contact")
    public ResponseEntity<?> submitContact(@Valid @RequestBody ContactRequest request) {
        ContactMessage msg = new ContactMessage();
        msg.setName(request.getName());
        msg.setEmail(request.getEmail());
        msg.setMessage(request.getMessage());
        ContactMessage saved = contactRepository.save(msg);
        emailService.sendContactNotification(saved);
        return ResponseEntity.ok(Map.of(
                "message", "Thank you, " + saved.getName() + "! Your message has been received.",
                "id", saved.getId()
        ));
    }
}