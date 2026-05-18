package com.qtai.domain.ai.api;

import com.qtai.domain.ai.domain.AiGeneratedAsset;
import com.qtai.domain.ai.domain.AiGenerationJob;
import com.qtai.domain.ai.domain.AiValidationLog;

public interface AiGenerationLogPort {

    AiGenerationJob saveJob(AiGenerationJob job);

    AiGeneratedAsset saveAsset(AiGeneratedAsset asset);

    AiValidationLog saveValidationLog(AiValidationLog validationLog);
}
