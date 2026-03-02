package com.example.agent.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AgentService {

    private final ChatClient chatClient;
    private final Map<String, List<Message>> sessionHistory = new ConcurrentHashMap<>();

    private static final String SYSTEM_PROMPT = """
            You are a helpful AI assistant. You can help users with various tasks
            including answering questions, writing code, analyzing data, and more.
            Be concise, accurate, and helpful in your responses.
            """;

    public AgentService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem(SYSTEM_PROMPT)
                .build();
    }

    public String chat(String message, String sessionId) {
        if (sessionId == null || sessionId.isBlank()) {
            sessionId = UUID.randomUUID().toString();
        }

        List<Message> history = sessionHistory.computeIfAbsent(sessionId, k -> new ArrayList<>());
        history.add(new UserMessage(message));

        List<Message> promptMessages = new ArrayList<>();
        promptMessages.add(new SystemMessage(SYSTEM_PROMPT));
        promptMessages.addAll(history);

        String response = chatClient.prompt(new Prompt(promptMessages))
                .call()
                .content();

        history.add(new AssistantMessage(response));

        return response;
    }

    public String getSessionId() {
        return UUID.randomUUID().toString();
    }

    public void clearSession(String sessionId) {
        sessionHistory.remove(sessionId);
    }
}
