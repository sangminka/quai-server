package com.qtai.domain.ai.application;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiGeneratedAsset;
import com.qtai.domain.ai.domain.AiGenerationJob;
import com.qtai.domain.ai.domain.AiTargetType;

// 미리준비된 AI생성물 외부 접근 경로로
public interface PreparedAiGenerationUseCase {

    AiGenerationJob requestBatchGeneration(BatchGenerationCommand command);

    AiGenerationJob requestAdminRegeneration(AdminRegenerationCommand command);

    AiGeneratedAsset generatePreparedContent(PreparedContentGenerationCommand command);

    record BatchGenerationCommand(
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            String prompt,
            String modelName) {
        public BatchGenerationCommand {
            rejectQaResponse(assetType);
        }
    }

    record AdminRegenerationCommand(
            Long sourceAssetId,
            Long requestedByAdminId,
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            String prompt,
            String modelName) {
        public AdminRegenerationCommand {
            rejectQaResponse(assetType);
        }
    }

    record PreparedContentGenerationCommand(
            AiAssetType assetType,
            AiTargetType targetType,
            Long targetId,
            Long promptVersionId,
            String prompt,
            String modelName) {
        public PreparedContentGenerationCommand {
            rejectQaResponse(assetType);
        }
    }

    private static void rejectQaResponse(AiAssetType assetType) {
        if (assetType == AiAssetType.QA_RESPONSE) {
            throw new IllegalArgumentException("F-15 Q&A must use FactQaUseCase.");
        }
    }
}
