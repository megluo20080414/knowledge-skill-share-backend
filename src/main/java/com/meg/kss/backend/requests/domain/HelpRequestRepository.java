package com.meg.kss.backend.requests.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HelpRequestRepository {

    HelpRequest save(HelpRequest request);

    Optional<HelpRequest> findById(UUID id);

    List<HelpRequest> findOpenRequests(int page, int size);

   
        List<HelpRequest> findByStatus(HelpRequestStatus status, int page, int size);
 
        List<HelpRequest> findAll(int page, int size);
}
