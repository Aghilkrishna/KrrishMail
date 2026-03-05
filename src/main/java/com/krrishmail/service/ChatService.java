package com.krrishmail.service;

import com.krrishmail.entity.ChatMessage;
import com.krrishmail.dto.ChatMessageRequest;
import com.krrishmail.dto.ChatMessageResponse;
import com.krrishmail.entity.User;
import com.krrishmail.repository.ChatMessageRepository;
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
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;

    public ChatMessageResponse sendMessage(ChatMessageRequest request) {
        User sender = getCurrentUser();
        User recipient = userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        ChatMessage chatMessage = ChatMessage.builder()
                .senderId(sender.getId())
                .recipientId(recipient.getId())
                .senderName(sender.getFullName())
                .recipientName(recipient.getFullName())
                .message(request.getMessage())
                .messageType(request.getMessageType() != null ? request.getMessageType() : "TEXT")
                .attachmentUrl(request.getAttachmentUrl())
                .sentAt(LocalDateTime.now())
                .isRead(false)
                .build();

        ChatMessage savedMessage = chatMessageRepository.save(chatMessage);
        return mapToResponse(savedMessage);
    }

    public List<ChatMessageResponse> getConversation(Long otherUserId) {
        User currentUser = getCurrentUser();
        List<ChatMessage> messages = chatMessageRepository.findConversation(currentUser.getId(), otherUserId);
        return messages.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ChatMessageResponse> getAllConversations() {
        User currentUser = getCurrentUser();
        List<ChatMessage> messages = chatMessageRepository.findAllConversations(currentUser.getId());
        return messages.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void markAsRead(Long messageId) {
        ChatMessage message = chatMessageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setIsRead(true);
        message.setReadAt(LocalDateTime.now());
        chatMessageRepository.save(message);
    }

    public void deleteMessage(Long messageId) {
        chatMessageRepository.deleteById(messageId);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    private ChatMessageResponse mapToResponse(ChatMessage message) {
        return ChatMessageResponse.builder()
                .id(message.getId())
                .senderId(message.getSenderId())
                .recipientId(message.getRecipientId())
                .senderName(message.getSenderName())
                .recipientName(message.getRecipientName())
                .message(message.getMessage())
                .sentAt(message.getSentAt())
                .isRead(message.getIsRead())
                .messageType(message.getMessageType())
                .attachmentUrl(message.getAttachmentUrl())
                .build();
    }
}



