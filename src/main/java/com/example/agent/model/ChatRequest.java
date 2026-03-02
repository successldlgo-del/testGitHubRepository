package com.example.agent.model;

import lombok.Data;

@Data
public class ChatRequest {
    private String message;
    private String sessionId;
}
