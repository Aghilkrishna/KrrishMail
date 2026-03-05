package com.krrishmail.controller;

import com.krrishmail.dto.ChatMessageRequest;
import com.krrishmail.dto.ChatMessageResponse;
import com.krrishmail.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chats")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/send")
    public ResponseEntity<ChatMessageResponse> sendMessage(@RequestBody ChatMessageRequest request) {
        ChatMessageResponse response = chatService.sendMessage(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/conversation/{userId}")
    public ResponseEntity<List<ChatMessageResponse>> getConversation(@PathVariable Long userId) {
        List<ChatMessageResponse> messages = chatService.getConversation(userId);
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ChatMessageResponse>> getAllConversations() {
        List<ChatMessageResponse> messages = chatService.getAllConversations();
        return ResponseEntity.ok(messages);
    }

    @PutMapping("/{messageId}/read")
    public ResponseEntity<String> markAsRead(@PathVariable Long messageId) {
        chatService.markAsRead(messageId);
        return ResponseEntity.ok("Message marked as read");
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<String> deleteMessage(@PathVariable Long messageId) {
        chatService.deleteMessage(messageId);
        return ResponseEntity.ok("Message deleted successfully");
    }
}


