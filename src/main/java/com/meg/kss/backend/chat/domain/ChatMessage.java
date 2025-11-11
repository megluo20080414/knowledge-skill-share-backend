package com.meg.kss.backend.chat.domain;

import java.time.Instant;
import java.util.UUID;

/**
 * ChatMessage represents a single message in a chat session.
 */
public class ChatMessage {

    private final UUID id;
    private final UUID sessionId;
    private final UUID senderId;
    private final String content;
    private final Instant sentAt;

    public ChatMessage(UUID id,
                       UUID sessionId,
                       UUID senderId,
                       String content,
                       Instant sentAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.senderId = senderId;
        this.content = content;
        this.sentAt = sentAt;
    }

    public static ChatMessage of(UUID sessionId, UUID senderId, String content) {
        return new ChatMessage(
                UUID.randomUUID(),
                sessionId,
                senderId,
                content,
                Instant.now()
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public UUID getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public Instant getSentAt() {
        return sentAt;
    }
}
