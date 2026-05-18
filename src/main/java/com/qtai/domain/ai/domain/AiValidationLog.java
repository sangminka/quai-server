package com.qtai.domain.ai.domain;

import java.time.Instant;
import java.util.Objects;

public class AiValidationLog {

    private final Long id;
    private final Long aiAssetId;
    private final Long validationReferenceJobId;
    private final Long checklistVersionId;
    private final int layer;
    private final AiValidationResult result;
    private final String checklistJson;
    private final AiValidationReviewerType reviewerType;
    private final Long reviewerAdminId;
    private final Instant createdAt;

    public AiValidationLog(
            Long id,
            Long aiAssetId,
            Long validationReferenceJobId,
            Long checklistVersionId,
            int layer,
            AiValidationResult result,
            String checklistJson,
            AiValidationReviewerType reviewerType,
            Long reviewerAdminId,
            Instant createdAt
    ) {
        this.id = id;
        this.aiAssetId = Objects.requireNonNull(aiAssetId);
        this.validationReferenceJobId = validationReferenceJobId;
        this.checklistVersionId = Objects.requireNonNull(checklistVersionId);
        this.layer = requireValidLayer(layer);
        this.result = Objects.requireNonNull(result);
        this.checklistJson = checklistJson;
        this.reviewerType = Objects.requireNonNull(reviewerType);
        this.reviewerAdminId = reviewerAdminId;
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public static AiValidationLog passed(
            Long aiAssetId,
            Long validationReferenceJobId,
            Long checklistVersionId,
            int layer,
            String checklistJson,
            AiValidationReviewerType reviewerType,
            Long reviewerAdminId) {
        return new AiValidationLog(
                null,
                aiAssetId,
                validationReferenceJobId,
                checklistVersionId,
                layer,
                AiValidationResult.PASSED,
                checklistJson,
                reviewerType,
                reviewerAdminId,
                Instant.now()
        );
    }

    public static AiValidationLog rejected(
            Long aiAssetId,
            Long validationReferenceJobId,
            Long checklistVersionId,
            int layer,
            String checklistJson,
            AiValidationReviewerType reviewerType,
            Long reviewerAdminId
    ) {
        return new AiValidationLog(
                null,
                aiAssetId,
                validationReferenceJobId,
                checklistVersionId,
                layer,
                AiValidationResult.REJECTED,
                checklistJson,
                reviewerType,
                reviewerAdminId,
                Instant.now()
        );
    }

    public static AiValidationLog needsReview(
            Long aiAssetId,
            Long validationReferenceJobId,
            Long checklistVersionId,
            int layer,
            String checklistJson,
            AiValidationReviewerType reviewerType,
            Long reviewerAdminId
    ) {
        return new AiValidationLog(
                null,
                aiAssetId,
                validationReferenceJobId,
                checklistVersionId,
                layer,
                AiValidationResult.NEEDS_REVIEW,
                checklistJson,
                reviewerType,
                reviewerAdminId,
                Instant.now()
        );
    }

    private static int requireValidLayer(int layer) {
        if (layer < 1 || layer > 3) {
            throw new IllegalArgumentException("AI validation layer must be between 1 and 3.");
        }
        return layer;
    }

    public Long id() {
        return id;
    }

    public Long aiAssetId() {
        return aiAssetId;
    }

    public Long validationReferenceJobId() {
        return validationReferenceJobId;
    }

    public Long checklistVersionId() {
        return checklistVersionId;
    }

    public int layer() {
        return layer;
    }

    public AiValidationResult result() {
        return result;
    }

    public String checklistJson() {
        return checklistJson;
    }

    public AiValidationReviewerType reviewerType() {
        return reviewerType;
    }

    public Long reviewerAdminId() {
        return reviewerAdminId;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
