package com.qtai.domain.ai.application;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiTargetType;
import com.qtai.domain.ai.domain.AiValidationLog;

public interface AiValidationUseCase {

    AiValidationLog validateGeneratedAsset(ValidateGeneratedAssetCommand command);

    record ValidateGeneratedAssetCommand(
            Long aiAssetId,
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            String payloadJson,
            Long validationReferenceJobId,
            Long checklistVersionId,
            int layer
    ) {
    }
}
