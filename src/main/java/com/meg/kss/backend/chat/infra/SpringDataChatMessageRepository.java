package com.meg.kss.backend.chat.infra;

import com.meg.kss.backend.chat.domain.ChatMessage;
import com.meg.kss.backend.chat.domain.ChatMessageRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

interface ChatMessageJpaRepository extends JpaRepository<ChatMessageEntity, UUID> {

    List<ChatMessageEntity> findBySessionIdOrderBySentAtAsc(UUID sessionId, PageRequest pageRequest);
}

@Repository
public class SpringDataChatMessageRepository implements ChatMessageRepository {

    private final ChatMessageJpaRepository jpaRepository;

    public SpringDataChatMessageRepository(ChatMessageJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public ChatMessage save(ChatMessage message) {
        ChatMessageEntity entity = ChatMessageEntity.fromDomain(message);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public List<ChatMessage> findBySessionId(UUID sessionId, int page, int size) {
        return jpaRepository
                .findBySessionIdOrderBySentAtAsc(sessionId, PageRequest.of(page, size))
                .stream()
                .map(ChatMessageEntity::toDomain)
                .toList();
    }
}
