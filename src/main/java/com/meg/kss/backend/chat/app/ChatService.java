package com.meg.kss.backend.chat.app;

import com.meg.kss.backend.chat.domain.ChatMessage;
import com.meg.kss.backend.chat.domain.ChatMessageRepository;
import com.meg.kss.backend.chat.domain.ChatSession;
import com.meg.kss.backend.chat.domain.ChatSessionRepository;
import com.meg.kss.backend.requests.domain.HelpRequest;
import com.meg.kss.backend.requests.domain.HelpRequestRepository;
import com.meg.kss.backend.requests.domain.HelpRequestStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Orchestrates chat sessions and messages.
 */
@Service
public class ChatService {

    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;
    private final HelpRequestRepository helpRequestRepository;

    public ChatService(ChatSessionRepository sessionRepository,
                       ChatMessageRepository messageRepository,
                       HelpRequestRepository helpRequestRepository) {
        this.sessionRepository = sessionRepository;
        this.messageRepository = messageRepository;
        this.helpRequestRepository = helpRequestRepository;
    }

    public ChatSession startOrGetSession(UUID requestId, UUID actorId) {
        HelpRequest request = helpRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Help request not found"));

        if (request.getStatus() == HelpRequestStatus.OPEN) {
            throw new IllegalStateException("Cannot start chat for an open request. It must be claimed first.");
        }

        UUID requesterId = request.getCreatedBy();
        UUID helperId = request.getClaimedBy();

        if (helperId == null) {
            throw new IllegalStateException("Help request has no helper assigned.");
        }

        if (!actorId.equals(requesterId) && !actorId.equals(helperId)) {
            throw new IllegalStateException("Only participants of the request can start or access the chat.");
        }

        return sessionRepository.findByRequestId(requestId)
                .orElseGet(() -> {
                    ChatSession session = ChatSession.start(requestId, requesterId, helperId);
                    return sessionRepository.save(session);
                });
    }

    public ChatMessage sendMessage(UUID sessionId, UUID senderId, String content) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Chat session not found"));

        if (!senderId.equals(session.getRequesterId()) && !senderId.equals(session.getHelperId())) {
            throw new IllegalStateException("Only participants of the chat can send messages.");
        }

        ChatMessage message = ChatMessage.of(sessionId, senderId, content);
        return messageRepository.save(message);
    }

    public List<ChatMessage> getMessages(UUID sessionId, int page, int size, UUID actorId) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Chat session not found"));

        if (!actorId.equals(session.getRequesterId()) && !actorId.equals(session.getHelperId())) {
            throw new IllegalStateException("Only participants of the chat can read messages.");
        }

        return messageRepository.findBySessionId(sessionId, page, size);
    }
}
