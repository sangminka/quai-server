package com.qtai.domain.ai.api;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiGenerationJobType;
import com.qtai.domain.ai.domain.AiTargetType;

public interface LlmClientPort {

    LlmResponse generate(LlmRequest request);

    record LlmRequest(
            AiGenerationJobType jobType,
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            String prompt,
            String modelName
    ) {
    }

    record LlmResponse(
            String payloadJson,
            String modelName,
            String promptHash,
            String sourceMetadata
    ) {
    }
}
