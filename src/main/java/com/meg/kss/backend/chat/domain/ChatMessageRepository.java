package com.meg.kss.backend.chat.domain;

import java.util.List;
import java.util.UUID;

/**
 * Port for persisting ChatMessage.
 */
public interface ChatMessageRepository {

    ChatMessage save(ChatMessage message);

    List<ChatMessage> findBySessionId(UUID sessionId, int page, int size);
}
