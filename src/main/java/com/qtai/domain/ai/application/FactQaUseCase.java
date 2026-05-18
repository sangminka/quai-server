package com.qtai.domain.ai.application;

import com.qtai.domain.ai.domain.AiGeneratedAsset;

// QA 용 유스케이스
public interface FactQaUseCase {

    AiGeneratedAsset answerSingleTurnQuestion(FactQaCommand command);

    record FactQaCommand(
            Long memberId,
            Long bibleVerseId,
            Long qaRequestId,
            String bibleReference,
            String question,
            Long promptVersionId,
            String modelName) {
    }
}
