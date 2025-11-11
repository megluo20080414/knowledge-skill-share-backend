package com.meg.kss.backend.requests.infra;

import com.meg.kss.backend.requests.domain.HelpRequest;
import com.meg.kss.backend.requests.domain.HelpRequestStatus;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "help_requests")
public class HelpRequestEntity {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "created_by", nullable = false, columnDefinition = "uuid")
    private UUID createdBy;

    @Column(name = "claimed_by", columnDefinition = "uuid")
    private UUID claimedBy;

    @Column(nullable = false)
@Enumerated(EnumType.STRING)
private HelpRequestStatus status;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected HelpRequestEntity() {
        // for JPA
    }

    public static HelpRequestEntity fromDomain(HelpRequest domain) {
        HelpRequestEntity e = new HelpRequestEntity();
        e.id = domain.getId();
        e.createdBy = domain.getCreatedBy();
        e.claimedBy = domain.getClaimedBy();
        e.status = domain.getStatus();
        e.title = domain.getTitle();
        e.description = domain.getDescription();
        e.createdAt = domain.getCreatedAt();
        return e;
    }

    public HelpRequest toDomain() {
        return new HelpRequest(
                id,
                createdBy,
                title,
                description,
                status,
                claimedBy,
                createdAt
        );
    }

    // getter / setter (這裡簡單給 few 個，或用 IDE 自動產生)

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
