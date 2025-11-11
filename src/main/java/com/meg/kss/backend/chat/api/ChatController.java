package com.meg.kss.backend.chat.api;

import com.meg.kss.backend.chat.app.ChatService;
import com.meg.kss.backend.chat.domain.ChatMessage;
import com.meg.kss.backend.chat.domain.ChatSession;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * REST API for chat sessions and messages.
 */
@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    public record StartSessionRequest(
            UUID requestId
    ) {}

    public record ChatSessionResponse(
            UUID id,
            UUID requestId,
            UUID requesterId,
            UUID helperId,
            Instant createdAt
    ) {
        public static ChatSessionResponse fromDomain(ChatSession s) {
            return new ChatSessionResponse(
                    s.getId(),
                    s.getRequestId(),
                    s.getRequesterId(),
                    s.getHelperId(),
                    s.getCreatedAt()
            );
        }
    }

    public record SendMessageRequest(
            @NotBlank String content
    ) {}

    public record ChatMessageResponse(
            UUID id,
            UUID sessionId,
            UUID senderId,
            String content,
            Instant sentAt
    ) {
        public static ChatMessageResponse fromDomain(ChatMessage m) {
            return new ChatMessageResponse(
                    m.getId(),
                    m.getSessionId(),
                    m.getSenderId(),
                    m.getContent(),
                    m.getSentAt()
            );
        }
    }

    @PostMapping("/sessions")
    @ResponseStatus(HttpStatus.CREATED)
    public ChatSessionResponse startSession(
            @RequestHeader("X-User-Id") UUID actorId,
            @RequestBody StartSessionRequest body) {

        ChatSession session = service.startOrGetSession(body.requestId(), actorId);
        return ChatSessionResponse.fromDomain(session);
    }

    @GetMapping("/sessions/{sessionId}/messages")
    public List<ChatMessageResponse> getMessages(
            @PathVariable UUID sessionId,
            @RequestHeader("X-User-Id") UUID actorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {

        return service.getMessages(sessionId, page, size, actorId)
                .stream()
                .map(ChatMessageResponse::fromDomain)
                .toList();
    }

    @PostMapping("/sessions/{sessionId}/messages")
    @ResponseStatus(HttpStatus.CREATED)
    public ChatMessageResponse sendMessage(
            @PathVariable UUID sessionId,
            @RequestHeader("X-User-Id") UUID senderId,
            @RequestBody SendMessageRequest body) {

        ChatMessage msg = service.sendMessage(sessionId, senderId, body.content());
        return ChatMessageResponse.fromDomain(msg);
    }
}
