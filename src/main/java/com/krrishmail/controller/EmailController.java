package com.krrishmail.controller;

import com.krrishmail.dto.EmailRequest;
import com.krrishmail.dto.EmailResponse;
import com.krrishmail.service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emails")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/compose")
    public ResponseEntity<EmailResponse> composeDraft(@Valid @RequestBody EmailRequest request) {
        EmailResponse response = emailService.composeDraft(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/send")
    public ResponseEntity<EmailResponse> sendEmail(@Valid @RequestBody EmailRequest request) {
        EmailResponse response = emailService.sendEmail(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/inbox")
    public ResponseEntity<List<EmailResponse>> getInbox() {
        List<EmailResponse> emails = emailService.getInbox();
        return ResponseEntity.ok(emails);
    }

    @GetMapping("/drafts")
    public ResponseEntity<List<EmailResponse>> getDrafts() {
        List<EmailResponse> emails = emailService.getDrafts();
        return ResponseEntity.ok(emails);
    }

    @GetMapping("/sent")
    public ResponseEntity<List<EmailResponse>> getSent() {
        List<EmailResponse> emails = emailService.getSent();
        return ResponseEntity.ok(emails);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmail(@PathVariable Long id) {
        emailService.deleteEmail(id);
        return ResponseEntity.ok("Email deleted successfully");
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<String> markAsRead(@PathVariable Long id) {
        emailService.markAsRead(id);
        return ResponseEntity.ok("Email marked as read");
    }

    @PutMapping("/{id}/star")
    public ResponseEntity<String> toggleStar(@PathVariable Long id) {
        emailService.toggleStar(id);
        return ResponseEntity.ok("Star toggled");
    }
}

