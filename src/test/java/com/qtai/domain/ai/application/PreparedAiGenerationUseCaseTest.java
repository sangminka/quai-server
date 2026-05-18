package com.qtai.domain.ai.application;

import com.qtai.domain.ai.domain.AiAssetType;
import com.qtai.domain.ai.domain.AiTargetType;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PreparedAiGenerationUseCaseTest {

    @Test
    void batchGenerationCommandRejectsQaResponseAssetType() {
        assertThatThrownBy(() -> new PreparedAiGenerationUseCase.BatchGenerationCommand(
                AiAssetType.QA_RESPONSE,
                AiTargetType.QA_REQUEST,
                1L,
                1L,
                "prompt",
                "deepseek-chat"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("F-15 Q&A must use FactQaUseCase.");
    }

    @Test
    void adminRegenerationCommandRejectsQaResponseAssetType() {
        assertThatThrownBy(() -> new PreparedAiGenerationUseCase.AdminRegenerationCommand(
                1L,
                1L,
                AiAssetType.QA_RESPONSE,
                AiTargetType.QA_REQUEST,
                1L,
                1L,
                "prompt",
                "deepseek-chat"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("F-15 Q&A must use FactQaUseCase.");
    }

    @Test
    void preparedGenerationCommandsAllowExplanationAndSimulatorAssets() {
        assertThatNoException().isThrownBy(() -> new PreparedAiGenerationUseCase.BatchGenerationCommand(
                AiAssetType.EXPLANATION,
                AiTargetType.QT_PASSAGE,
                1L,
                1L,
                "prompt",
                "deepseek-chat"));

        assertThatNoException().isThrownBy(() -> new PreparedAiGenerationUseCase.AdminRegenerationCommand(
                1L,
                1L,
                AiAssetType.SIMULATOR,
                AiTargetType.QT_PASSAGE,
                1L,
                1L,
                "prompt",
                "deepseek-chat"));
    }
}
