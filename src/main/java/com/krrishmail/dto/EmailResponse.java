package com.krrishmail.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailResponse {

    private Long id;

    private String senderName;

    private String subject;

    private String body;

    private List<String> recipients;

    private LocalDateTime createdAt;

    private LocalDateTime sentAt;

    private String status;

    private Boolean isStarred;
}

