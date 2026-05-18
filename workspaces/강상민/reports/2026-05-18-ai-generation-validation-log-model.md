# Report - 2026-05-18 ai-generation-validation-log-model

## 변경 내용

- 원본 문서 전체를 작업 폴더로 옮기지 않고, 이번 작업에 필요한 기준 문서만 workflow에 색인화했다.
- `domain.ai`의 생성 작업 모델을 `ai_generation_jobs` 기준으로 정리했다.
  - `jobType`, `targetType`, `targetId`, `promptVersionId`
  - 상태값 `QUEUED`, `RUNNING`, `SUCCEEDED`, `FAILED`, `CANCELLED`
- AI 산출물 모델을 `ai_generated_assets` 기준으로 정리했다.
  - `assetType`, `targetType`, `targetId`, `payloadJson`
  - 상태값 `VALIDATING`, `APPROVED`, `REJECTED`, `HIDDEN`
- AI 검증 로그 모델을 `ai_validation_logs` 기준으로 정리했다.
  - `validationReferenceJobId`, `checklistVersionId`, `layer`, `result`, `checklistJson`, `reviewerType`
  - 결과값 `PASSED`, `REJECTED`, `NEEDS_REVIEW`
  - 검증자 유형 `AUTO`, `ADMIN`, `ADVISOR`
- application/api port record를 새 도메인 모델 용어에 맞춰 컴파일 가능하게 수정했다.

## 검증 결과

```text
.\gradlew.bat test
BUILD SUCCESSFUL in 5s
```

## 남은 리스크

- 아직 JPA Entity, Repository, DB migration은 없다.
- `AiValidationLog`는 현재 순수 도메인 모델만 정리된 상태라 실제 검증 정책 구현과 저장 어댑터가 후속으로 필요하다.
- 현재 폴더는 Git 저장소로 인식되지 않아 브랜치/PR 상태를 확인하지 못했다.

## 다음 작업

1. `AiGenerationUseCase`, `AiValidationUseCase`, `FactQaUseCase` 구현 클래스의 책임을 나눈다.
2. `AiGenerationLogPort` 저장 어댑터/JPA Entity 설계를 추가한다.
3. F-02 사전 생성 경로와 F-15 단발 Q&A 경로를 같은 로그 모델에 연결하되, 사용자 요청 해설 생성은 만들지 않는다.
