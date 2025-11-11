package com.meg.kss.backend.chat.domain;

import java.time.Instant;
import java.util.UUID;

/**
 * ChatSession represents a chat room between requester and helper
 * for a specific help request.
 */
public class ChatSession {

    private final UUID id;
    private final UUID requestId;
    private final UUID requesterId;
    private final UUID helperId;
    private final Instant createdAt;

    public ChatSession(UUID id,
                       UUID requestId,
                       UUID requesterId,
                       UUID helperId,
                       Instant createdAt) {
        this.id = id;
        this.requestId = requestId;
        this.requesterId = requesterId;
        this.helperId = helperId;
        this.createdAt = createdAt;
    }

    public static ChatSession start(UUID requestId, UUID requesterId, UUID helperId) {
        return new ChatSession(
                UUID.randomUUID(),
                requestId,
                requesterId,
                helperId,
                Instant.now()
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getRequestId() {
        return requestId;
    }

    public UUID getRequesterId() {
        return requesterId;
    }

    public UUID getHelperId() {
        return helperId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
