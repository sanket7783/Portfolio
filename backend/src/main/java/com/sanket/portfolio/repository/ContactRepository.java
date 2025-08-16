package com.sanket.portfolio.repository;

import com.sanket.portfolio.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    List<Contact> findAllByOrderByCreatedAtDesc();
    
    List<Contact> findByIsReadOrderByCreatedAtDesc(boolean isRead);
    
    long countByIsRead(boolean isRead);
} 