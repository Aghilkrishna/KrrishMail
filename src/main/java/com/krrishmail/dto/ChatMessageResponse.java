package com.krrishmail.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessageResponse {

    private Long id;

    private Long senderId;

    private Long recipientId;

    private String senderName;

    private String recipientName;

    private String message;

    private LocalDateTime sentAt;

    private Boolean isRead;

    private String messageType;

    private String attachmentUrl;
}


