package com.krrishmail.repository;

import com.krrishmail.entity.Email;
import com.krrishmail.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailRepository extends JpaRepository<Email, Long> {

    List<Email> findBySender(User sender);

    @Query("SELECT e FROM Email e WHERE e.sender = :user AND e.status = 'DRAFT'")
    List<Email> findDraftsByUser(User user);

    @Query("SELECT e FROM Email e WHERE e.sender = :user AND e.status = 'SENT'")
    List<Email> findSentByUser(User user);
}

