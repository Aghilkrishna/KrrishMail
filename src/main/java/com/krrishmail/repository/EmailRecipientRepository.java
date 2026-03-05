package com.krrishmail.repository;

import com.krrishmail.entity.EmailRecipient;
import com.krrishmail.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailRecipientRepository extends JpaRepository<EmailRecipient, Long> {

    @Query("SELECT er FROM EmailRecipient er WHERE er.recipient = :user AND er.isDeleted = false")
    List<EmailRecipient> findInboxByUser(User user);

    @Query("SELECT er FROM EmailRecipient er WHERE er.recipient = :user AND er.isArchived = true")
    List<EmailRecipient> findArchivedByUser(User user);

    @Query("SELECT er FROM EmailRecipient er WHERE er.recipient = :user AND er.isRead = false")
    List<EmailRecipient> findUnreadByUser(User user);
}

