package com.qtai.domain.ai.application;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiGeneratedAsset;
import com.qtai.domain.ai.domain.AiTargetType;

public interface AiGenerationUseCase {

    AiGeneratedAsset generatePreparedContent(GeneratePreparedContentCommand command);

    record GeneratePreparedContentCommand(
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            String prompt,
            String modelName
    ) {
        public GeneratePreparedContentCommand {
            if (assetType == AiAssetType.QA_RESPONSE) {
                throw new IllegalArgumentException("F-15 Q&A must use FactQaUseCase.");
            }
        }
    }
}
