package com.meg.kss.backend.chat.infra;

import com.meg.kss.backend.chat.domain.ChatSession;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "chat_sessions")
public class ChatSessionEntity {

    @Id
    private UUID id;

    // 💡 CRITICAL FIX: Add unique = true to prevent multiple sessions
    // for the same help request ID.
    @Column(nullable = false, unique = true) 
    private UUID requestId;

    @Column(nullable = false)
    private UUID requesterId;

    @Column(nullable = false)
    private UUID helperId;

    @Column(nullable = false)
    private Instant createdAt;

    protected ChatSessionEntity() {
        // JPA only
    }

    public ChatSessionEntity(UUID id,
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

    public static ChatSessionEntity fromDomain(ChatSession session) {
        return new ChatSessionEntity(
                session.getId(),
                session.getRequestId(),
                session.getRequesterId(),
                session.getHelperId(),
                session.getCreatedAt()
        );
    }

    public ChatSession toDomain() {
        return new ChatSession(
                id,
                requestId,
                requesterId,
                helperId,
                createdAt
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