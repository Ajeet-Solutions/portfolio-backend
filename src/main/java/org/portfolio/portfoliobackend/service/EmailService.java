package org.portfolio.portfoliobackend.service;

import org.portfolio.portfoliobackend.model.ContactMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    public void sendContactNotification(ContactMessage msg) {
        log.info("NEW RECRUITER MESSAGE -> Name: {} | Email: {} | Message: {}",
                msg.getName(), msg.getEmail(), msg.getMessage());
    }
}