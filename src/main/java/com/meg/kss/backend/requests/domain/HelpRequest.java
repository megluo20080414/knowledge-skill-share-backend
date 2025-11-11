package com.meg.kss.backend.requests.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class HelpRequest {

    private final UUID id;
    private final UUID createdBy;
    private UUID claimedBy;
    private HelpRequestStatus status;
    private final String title;
    private final String description;
    private final Instant createdAt;

    public HelpRequest(UUID id,
                       UUID createdBy,
                       String title,
                       String description,
                       HelpRequestStatus status,
                       UUID claimedBy,
                       Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.createdBy = Objects.requireNonNull(createdBy);
        this.title = Objects.requireNonNull(title);
        this.description = description;
        this.status = status != null ? status : HelpRequestStatus.OPEN;
        this.claimedBy = claimedBy;
        this.createdAt = createdAt != null ? createdAt : Instant.now();
    }

    public static HelpRequest createNew(UUID createdBy,
                                        String title,
                                        String description) {
        return new HelpRequest(
                UUID.randomUUID(),
                createdBy,
                title,
                description,
                HelpRequestStatus.OPEN,
                null,
                Instant.now()
        );
    }

    public void claim(UUID helperId) {
        if (status != HelpRequestStatus.OPEN) {
            throw new IllegalStateException("Help request is not open.");
        }
        if (createdBy.equals(helperId)) {
            throw new IllegalStateException("Owner cannot claim their own request.");
        }
        this.claimedBy = helperId;
        this.status = HelpRequestStatus.IN_PROGRESS;
    }

    public void complete(UUID actorId) {
        if (status != HelpRequestStatus.IN_PROGRESS) {
            throw new IllegalStateException("Help request is not in progress.");
        }
        if (!createdBy.equals(actorId)) {
            throw new IllegalStateException("Only the requester can complete the help request.");
        }
        this.status = HelpRequestStatus.COMPLETED;
    }

    // getters 只讀，不提供 setter，維持聚合不變條件由方法控制

    public UUID getId() {
        return id;
    }

    public UUID getCreatedBy() {
        return createdBy;
    }

    public UUID getClaimedBy() {
        return claimedBy;
    }

    public HelpRequestStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
