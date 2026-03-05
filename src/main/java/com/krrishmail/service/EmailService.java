package com.krrishmail.service;

import com.krrishmail.dto.EmailRequest;
import com.krrishmail.dto.EmailResponse;
import com.krrishmail.entity.Email;
import com.krrishmail.entity.EmailRecipient;
import com.krrishmail.entity.User;
import com.krrishmail.repository.EmailRecipientRepository;
import com.krrishmail.repository.EmailRepository;
import com.krrishmail.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EmailService {

    private final EmailRepository emailRepository;
    private final EmailRecipientRepository emailRecipientRepository;
    private final UserRepository userRepository;

    public EmailResponse composeDraft(EmailRequest request) {
        User sender = getCurrentUser();

        Email email = Email.builder()
                .sender(sender)
                .subject(request.getSubject())
                .body(request.getBody())
                .status(Email.EmailStatus.DRAFT)
                .isStarred(false)
                .build();

        Email savedEmail = emailRepository.save(email);
        return mapToResponse(savedEmail);
    }

    public EmailResponse sendEmail(EmailRequest request) {
        User sender = getCurrentUser();

        Email email = Email.builder()
                .sender(sender)
                .subject(request.getSubject())
                .body(request.getBody())
                .status(Email.EmailStatus.SENT)
                .sentAt(LocalDateTime.now())
                .isStarred(false)
                .build();

        Email savedEmail = emailRepository.save(email);

        // Add recipients
        if (request.getToRecipients() != null && !request.getToRecipients().isEmpty()) {
            addRecipients(savedEmail, request.getToRecipients(), EmailRecipient.RecipientType.TO);
        }

        if (request.getCcRecipients() != null && !request.getCcRecipients().isEmpty()) {
            addRecipients(savedEmail, request.getCcRecipients(), EmailRecipient.RecipientType.CC);
        }

        if (request.getBccRecipients() != null && !request.getBccRecipients().isEmpty()) {
            addRecipients(savedEmail, request.getBccRecipients(), EmailRecipient.RecipientType.BCC);
        }

        return mapToResponse(savedEmail);
    }

    private void addRecipients(Email email, List<String> emailAddresses, EmailRecipient.RecipientType type) {
        for (String emailAddress : emailAddresses) {
            try {
                User recipient = userRepository.findByEmail(emailAddress)
                        .orElseThrow(() -> new RuntimeException("User not found: " + emailAddress));

                EmailRecipient emailRecipient = EmailRecipient.builder()
                        .email(email)
                        .recipient(recipient)
                        .recipientType(type)
                        .isRead(false)
                        .isDeleted(false)
                        .isArchived(false)
                        .build();

                emailRecipientRepository.save(emailRecipient);
            } catch (Exception e) {
                // Log error and continue
                System.err.println("Error adding recipient: " + e.getMessage());
            }
        }
    }

    public List<EmailResponse> getInbox() {
        User currentUser = getCurrentUser();
        List<EmailRecipient> inbox = emailRecipientRepository.findInboxByUser(currentUser);
        return inbox.stream()
                .map(er -> mapToResponse(er.getEmail()))
                .collect(Collectors.toList());
    }

    public List<EmailResponse> getDrafts() {
        User currentUser = getCurrentUser();
        List<Email> drafts = emailRepository.findDraftsByUser(currentUser);
        return drafts.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<EmailResponse> getSent() {
        User currentUser = getCurrentUser();
        List<Email> sent = emailRepository.findSentByUser(currentUser);
        return sent.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void deleteEmail(Long emailId) {
        User currentUser = getCurrentUser();
        Email email = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));

        if (!email.getSender().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        // Mark all recipient entries as deleted
        List<EmailRecipient> recipients = emailRecipientRepository.findAll();
        recipients.stream()
                .filter(er -> er.getEmail().getId().equals(emailId))
                .forEach(er -> {
                    er.setIsDeleted(true);
                    emailRecipientRepository.save(er);
                });
    }

    public void markAsRead(Long emailId) {
        User currentUser = getCurrentUser();
        List<EmailRecipient> recipients = emailRecipientRepository.findAll();
        recipients.stream()
                .filter(er -> er.getEmail().getId().equals(emailId) && er.getRecipient().getId().equals(currentUser.getId()))
                .forEach(er -> {
                    er.setIsRead(true);
                    er.setReadAt(LocalDateTime.now());
                    emailRecipientRepository.save(er);
                });
    }

    public void toggleStar(Long emailId) {
        Email email = emailRepository.findById(emailId)
                .orElseThrow(() -> new RuntimeException("Email not found"));
        email.setIsStarred(!email.getIsStarred());
        emailRepository.save(email);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    private EmailResponse mapToResponse(Email email) {
        return EmailResponse.builder()
                .id(email.getId())
                .senderName(email.getSender().getFullName())
                .subject(email.getSubject())
                .body(email.getBody())
                .createdAt(email.getCreatedAt())
                .sentAt(email.getSentAt())
                .status(email.getStatus().toString())
                .isStarred(email.getIsStarred())
                .build();
    }
}

