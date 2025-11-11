package com.meg.kss.backend.chat.domain;

import java.util.Optional;
import java.util.UUID;

/**
 * Port for persisting ChatSession.
 */
public interface ChatSessionRepository {

    ChatSession save(ChatSession session);

    Optional<ChatSession> findById(UUID id);

    Optional<ChatSession> findByRequestId(UUID requestId);
}
