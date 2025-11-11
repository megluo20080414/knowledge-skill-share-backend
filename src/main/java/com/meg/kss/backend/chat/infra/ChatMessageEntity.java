package com.meg.kss.backend.chat.infra;

import com.meg.kss.backend.chat.domain.ChatMessage;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "chat_messages")
public class ChatMessageEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID sessionId;

    @Column(nullable = false)
    private UUID senderId;

    @Column(nullable = false, length = 2000)
    private String content;

    @Column(nullable = false)
    private Instant sentAt;

    protected ChatMessageEntity() {
        // JPA only
    }

    public ChatMessageEntity(UUID id,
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

    public static ChatMessageEntity fromDomain(ChatMessage msg) {
        return new ChatMessageEntity(
                msg.getId(),
                msg.getSessionId(),
                msg.getSenderId(),
                msg.getContent(),
                msg.getSentAt()
        );
    }

    public ChatMessage toDomain() {
        return new ChatMessage(
                id,
                sessionId,
                senderId,
                content,
                sentAt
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
