package com.meg.kss.backend.requests.app;

import com.meg.kss.backend.requests.domain.HelpRequest;
import com.meg.kss.backend.requests.domain.HelpRequestRepository;
import com.meg.kss.backend.requests.domain.HelpRequestStatus;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class HelpRequestService {

    private final HelpRequestRepository repository;

    public HelpRequestService(HelpRequestRepository repository) {
        this.repository = repository;
    }

    public HelpRequest createHelpRequest(UUID createdBy,
                                         String title,
                                         String description) {
        HelpRequest request = HelpRequest.createNew(createdBy, title, description);
        return repository.save(request);
    }

    public List<HelpRequest> listOpenRequests(int page, int size) {
        return repository.findOpenRequests(page, size);
    }

    public HelpRequest claimRequest(UUID requestId, UUID helperId) {
        HelpRequest request = repository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Help request not found"));

        request.claim(helperId);
        return repository.save(request);
    }

    public HelpRequest completeRequest(UUID requestId, UUID actorId) {
        HelpRequest request = repository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Help request not found"));

        request.complete(actorId);
        return repository.save(request);
    }

    public List<HelpRequest> listAllRequests(int page, int size) {
        return repository.findAll(page, size);
    }
    
    public List<HelpRequest> listByStatus(HelpRequestStatus status, int page, int size) {
        return repository.findByStatus(status, page, size);
    }
}
