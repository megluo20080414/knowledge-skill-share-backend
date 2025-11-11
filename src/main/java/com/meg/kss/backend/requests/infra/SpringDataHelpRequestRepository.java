package com.meg.kss.backend.requests.infra;

import com.meg.kss.backend.requests.domain.HelpRequest;
import com.meg.kss.backend.requests.domain.HelpRequestRepository;
import com.meg.kss.backend.requests.domain.HelpRequestStatus;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

interface HelpRequestJpaRepository extends JpaRepository<HelpRequestEntity, UUID> {

    List<HelpRequestEntity> findByStatusOrderByCreatedAtDesc(HelpRequestStatus status,
                                                             PageRequest pageRequest);
}

@Repository
public class SpringDataHelpRequestRepository implements HelpRequestRepository {

    private final HelpRequestJpaRepository jpaRepository;

    public SpringDataHelpRequestRepository(HelpRequestJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public HelpRequest save(HelpRequest request) {
        HelpRequestEntity entity = HelpRequestEntity.fromDomain(request);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public Optional<HelpRequest> findById(UUID id) {
        return jpaRepository.findById(id).map(HelpRequestEntity::toDomain);
    }

    @Override
    public List<HelpRequest> findOpenRequests(int page, int size) {
        return jpaRepository
                .findByStatusOrderByCreatedAtDesc(
                        HelpRequestStatus.OPEN,
                        PageRequest.of(page, size)
                )
                .stream()
                .map(HelpRequestEntity::toDomain)
                .toList();
    }
 
    @Override
    public List<HelpRequest> findByStatus(HelpRequestStatus status, int page, int size) {
        return jpaRepository
                .findByStatusOrderByCreatedAtDesc(status, PageRequest.of(page, size))
                .stream()
                .map(HelpRequestEntity::toDomain)
                .toList();
    }
 
    @Override
    public List<HelpRequest> findAll(int page, int size) {
        return jpaRepository.findAll(PageRequest.of(page, size))
                .stream()
                .map(HelpRequestEntity::toDomain)
                .toList();
    }
}
