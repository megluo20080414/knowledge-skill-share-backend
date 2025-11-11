package com.meg.kss.backend.chat.infra;

import com.meg.kss.backend.chat.domain.ChatSession;
import com.meg.kss.backend.chat.domain.ChatSessionRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

interface ChatSessionJpaRepository extends JpaRepository<ChatSessionEntity, UUID> {

    Optional<ChatSessionEntity> findByRequestId(UUID requestId);
}

@Repository
public class SpringDataChatSessionRepository implements ChatSessionRepository {

    private final ChatSessionJpaRepository jpaRepository;

    public SpringDataChatSessionRepository(ChatSessionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public ChatSession save(ChatSession session) {
        ChatSessionEntity entity = ChatSessionEntity.fromDomain(session);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public Optional<ChatSession> findById(UUID id) {
        return jpaRepository.findById(id).map(ChatSessionEntity::toDomain);
    }

    @Override
    public Optional<ChatSession> findByRequestId(UUID requestId) {
        return jpaRepository.findByRequestId(requestId).map(ChatSessionEntity::toDomain);
    }
}
