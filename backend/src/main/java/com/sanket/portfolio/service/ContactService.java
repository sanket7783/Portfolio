package com.sanket.portfolio.service;

import com.sanket.portfolio.model.Contact;
import com.sanket.portfolio.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ContactService {
    
    @Autowired
    private ContactRepository contactRepository;
    
    @Autowired
    private JavaMailSender mailSender;
    
    public Contact saveContact(Contact contact) {
        Contact savedContact = contactRepository.save(contact);
        
        // Send email notification
        sendEmailNotification(savedContact);
        
        return savedContact;
    }
    
    public List<Contact> getAllContacts() {
        return contactRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public Optional<Contact> getContactById(Long id) {
        return contactRepository.findById(id);
    }
    
    public Contact markAsRead(Long id) {
        Optional<Contact> contactOpt = contactRepository.findById(id);
        if (contactOpt.isPresent()) {
            Contact contact = contactOpt.get();
            contact.setRead(true);
            return contactRepository.save(contact);
        }
        return null;
    }
    
    public long getUnreadCount() {
        return contactRepository.countByIsRead(false);
    }
    
    public List<Contact> getUnreadContacts() {
        return contactRepository.findByIsReadOrderByCreatedAtDesc(false);
    }
    
    private void sendEmailNotification(Contact contact) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("sanket.hambir.77@gmail.com"); // Your email
            message.setSubject("New Contact Form Submission: " + contact.getSubject());
            message.setText(String.format(
                "New contact form submission received:\n\n" +
                "Name: %s\n" +
                "Email: %s\n" +
                "Subject: %s\n" +
                "Message: %s\n\n" +
                "Submitted at: %s",
                contact.getName(),
                contact.getEmail(),
                contact.getSubject(),
                contact.getMessage(),
                contact.getCreatedAt()
            ));
            
            mailSender.send(message);
        } catch (Exception e) {
            // Log the error but don't fail the contact save
            System.err.println("Failed to send email notification: " + e.getMessage());
        }
    }
} 