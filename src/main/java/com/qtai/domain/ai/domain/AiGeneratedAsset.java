package com.qtai.domain.ai.domain;

import java.time.Instant;
import java.util.Objects;

public class AiGeneratedAsset {

    private final Long id;
    private final Long generationJobId;
    private final AiAssetType assetType;
    private final AiTargetType targetType;
    private final Long targetId;
    private final String payloadJson;
    private final AiAssetStatus status;
    private final Instant createdAt;
    private final Instant updatedAt;

    public AiGeneratedAsset(
            Long id,
            Long generationJobId,
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            String payloadJson,
            AiAssetStatus status,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.generationJobId = Objects.requireNonNull(generationJobId);
        this.assetType = Objects.requireNonNull(assetType);
        this.targetType = Objects.requireNonNull(targetType);
        this.targetId = Objects.requireNonNull(targetId);
        this.payloadJson = Objects.requireNonNull(payloadJson);
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = updatedAt;
    }

    public static AiGeneratedAsset validating(
            Long generationJobId,
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            String payloadJson) {
        return new AiGeneratedAsset(
                null,
                generationJobId,
                assetType,
                targetType,
                targetId,
                payloadJson,
                AiAssetStatus.VALIDATING,
                Instant.now(),
                null);
    }

    public Long id() {
        return id;
    }

    public Long generationJobId() {
        return generationJobId;
    }

    public AiAssetType assetType() {
        return assetType;
    }

    public AiTargetType targetType() {
        return targetType;
    }

    public Long targetId() {
        return targetId;
    }

    public String payloadJson() {
        return payloadJson;
    }

    public AiAssetStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }
}
