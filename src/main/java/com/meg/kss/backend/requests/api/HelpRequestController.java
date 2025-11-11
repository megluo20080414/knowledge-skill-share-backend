package com.meg.kss.backend.requests.api;

import com.meg.kss.backend.requests.app.HelpRequestService;
import com.meg.kss.backend.requests.domain.HelpRequest;
import com.meg.kss.backend.requests.domain.HelpRequestStatus;

import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/requests")
public class HelpRequestController {

    private final HelpRequestService service;

    public HelpRequestController(HelpRequestService service) {
        this.service = service;
    }

    // DTOs
    public record CreateHelpRequestRequest(
            @NotBlank String title,
            String description
    ) {}

    public record HelpRequestResponse(
            UUID id,
            UUID createdBy,
            UUID claimedBy,
            String status,
            String title,
            String description
    ) {
        public static HelpRequestResponse fromDomain(HelpRequest hr) {
            return new HelpRequestResponse(
                    hr.getId(),
                    hr.getCreatedBy(),
                    hr.getClaimedBy(),
                    hr.getStatus().name(),
                    hr.getTitle(),
                    hr.getDescription()
            );
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HelpRequestResponse createRequest(
            @RequestHeader("X-User-Id") UUID userId,
            @RequestBody CreateHelpRequestRequest body) {

        HelpRequest hr = service.createHelpRequest(userId, body.title(), body.description());
        return HelpRequestResponse.fromDomain(hr);
    }

@GetMapping
public List<HelpRequestResponse> listRequests(
        @RequestParam(defaultValue = "OPEN") String status,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size) {

    List<HelpRequest> requests;

    // 判斷 status 是否為 ALL
    if (status.equalsIgnoreCase("ALL")) {
        requests = service.listAllRequests(page, size);
    } else {
        try {
            HelpRequestStatus parsedStatus = HelpRequestStatus.valueOf(status.toUpperCase());
            requests = service.listByStatus(parsedStatus, page, size);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status value: " + status);
        }
    }

    return requests.stream()
            .map(HelpRequestResponse::fromDomain)
            .toList();
}


    @PostMapping("/{id}/claim")
    public HelpRequestResponse claim(
            @PathVariable UUID id,
            @RequestHeader("X-User-Id") UUID helperId) {

        HelpRequest hr = service.claimRequest(id, helperId);
        return HelpRequestResponse.fromDomain(hr);
    }

    @PostMapping("/{id}/complete")
    public HelpRequestResponse complete(
            @PathVariable UUID id,
            @RequestHeader("X-User-Id") UUID actorId) {

        HelpRequest hr = service.completeRequest(id, actorId);
        return HelpRequestResponse.fromDomain(hr);
    }
}
