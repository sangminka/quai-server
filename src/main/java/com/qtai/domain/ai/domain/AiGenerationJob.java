package com.qtai.domain.ai.domain;

import java.time.Instant;
import java.util.Objects;

public class AiGenerationJob {

    private final Long id;
    private final AiGenerationJobType jobType;
    private final AiTargetType targetType;
    private final Long targetId;
    private final Long promptVersionId;
    private final AiGenerationStatus status;
    private final Long requestedByAdminId;
    private final Instant startedAt;
    private final Instant finishedAt;
    private final String errorMessage;
    private final Instant createdAt;
    private final Instant updatedAt;

    public AiGenerationJob(
            Long id,
            AiGenerationJobType jobType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            AiGenerationStatus status,
            Long requestedByAdminId,
            Instant startedAt,
            Instant finishedAt,
            String errorMessage,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.jobType = Objects.requireNonNull(jobType);
        this.targetType = Objects.requireNonNull(targetType);
        this.targetId = Objects.requireNonNull(targetId);
        this.promptVersionId = Objects.requireNonNull(promptVersionId);
        this.status = Objects.requireNonNull(status);
        this.requestedByAdminId = requestedByAdminId;
        this.startedAt = startedAt;
        this.finishedAt = finishedAt;
        this.errorMessage = errorMessage;
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = updatedAt;
    }

    public static AiGenerationJob queued(
            AiGenerationJobType jobType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            Long requestedByAdminId) {
        return new AiGenerationJob(
                null,
                jobType,
                targetType,
                targetId,
                promptVersionId,
                AiGenerationStatus.QUEUED,
                requestedByAdminId,
                null,
                null,
                null,
                Instant.now(),
                null);
    }

    public Long id() {
        return id;
    }

    public AiGenerationJobType jobType() {
        return jobType;
    }

    public AiTargetType targetType() {
        return targetType;
    }

    public Long targetId() {
        return targetId;
    }

    public Long promptVersionId() {
        return promptVersionId;
    }

    public AiGenerationStatus status() {
        return status;
    }

    public Long requestedByAdminId() {
        return requestedByAdminId;
    }

    public Instant startedAt() {
        return startedAt;
    }

    public Instant finishedAt() {
        return finishedAt;
    }

    public String errorMessage() {
        return errorMessage;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }
}
