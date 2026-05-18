package com.qtai.domain.ai.api;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiTargetType;
import com.qtai.domain.ai.domain.AiValidationResult;

public interface AiValidationPolicyPort {

    ValidationResult validate(ValidationRequest request);

    record ValidationRequest(
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            String payloadJson,
            Long checklistVersionId,
            int layer
    ) {
    }

    record ValidationResult(
            AiValidationResult result,
            String failureReason,
            String checklistJson
    ) {
        public boolean passed() {
            return result == AiValidationResult.PASSED;
        }
    }
}
