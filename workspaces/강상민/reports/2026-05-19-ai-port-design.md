# Report - 2026-05-19 ai-port-design

## 변경 내용

- 배치/관리자 트리거 전용 AI 생성 경계를 `PreparedAiGenerationUseCase`로 분리했다.
- 기존의 모호한 `AiGenerationUseCase`는 제거하고, 사전 생성 경로가 사용자 Q&A 경로와 이름상 섞이지 않도록 정리했다.
- `PreparedAiGenerationUseCase`에 배치 생성 요청과 관리자 재생성 요청 Command를 분리했다.
  - `BatchGenerationCommand`
  - `AdminRegenerationCommand`
- 두 Command 모두 `AiAssetType.QA_RESPONSE`를 거부하도록 하여 F-15 Q&A가 사전 생성 경로로 들어오지 못하게 했다.
- `FactQaUseCase`는 사용자 단발 Q&A 전용 경계로 유지했다.
- 경계 검증 테스트 `PreparedAiGenerationUseCaseTest`를 추가했다.

## 검증 결과

### TDD RED

```text
.\gradlew.bat test --tests com.qtai.domain.ai.application.PreparedAiGenerationUseCaseTest
BUILD FAILED
error: package PreparedAiGenerationUseCase does not exist
```

### TDD GREEN

```text
.\gradlew.bat test --tests com.qtai.domain.ai.application.PreparedAiGenerationUseCaseTest
BUILD SUCCESSFUL in 2s
```

### 전체 테스트

```text
.\gradlew.bat test
BUILD SUCCESSFUL in 4s
```

### 금지 기능/금지 데이터 검색

```text
rg -n "AI 자유|자유 챗봇|다중 턴|\bSSE\b|/ai/sessions|\bRAG\b|ChromaDB|vector DB|Elasticsearch|Kafka|Kubernetes|\bHelm\b|교회 인증|AI 찬양|직접 YouTube URL|개역개정|\bESV\b|\bNIV\b|Scripture Union|Duranno" src build.gradle settings.gradle
```

결과: 매칭 없음

## 남은 리스크

- 현재 원격 저장소에는 `dev` 브랜치가 없고 `master`만 존재한다. 문서상 PR 대상인 `dev`와 실제 저장소 상태가 다르므로 Lead 확인이 필요하다.
- 이번 작업은 Interface 경계 설계와 Command 검증까지이며, 실제 UseCase 구현 클래스, JPA 저장 어댑터, LLM 호출 구현은 포함하지 않았다.
- 사용자 API가 `PreparedAiGenerationUseCase`를 직접 호출하지 못하게 하는 구조적 검증은 컨트롤러/서비스가 생긴 뒤 추가 테스트가 필요하다.

## PR 본문 초안

```markdown
## 변경 내용

- `PreparedAiGenerationUseCase`를 추가해 배치/관리자 트리거용 AI 사전 생성 경계를 분리했습니다.
- `BatchGenerationCommand`, `AdminRegenerationCommand`를 분리했습니다.
- 두 Command에서 `QA_RESPONSE`를 거부해 F-15 Q&A가 사전 생성 경로로 섞이지 않도록 했습니다.
- `PreparedAiGenerationUseCaseTest`를 추가해 경계 조건을 검증했습니다.

## 검증

- `.\gradlew.bat test --tests com.qtai.domain.ai.application.PreparedAiGenerationUseCaseTest`
- `.\gradlew.bat test`
- 금지 기능/금지 데이터 패턴 검색: 매칭 없음

## 남은 리스크

- 원격에 `dev` 브랜치가 없어 현재는 `master` 기준 작업입니다.
- 실제 UseCase 구현, 저장 어댑터, LLM 호출 구현은 후속 작업입니다.
```
