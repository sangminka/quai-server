# Workflow - 2026-05-19 ai-port-design

| 항목 | 내용 |
| --- | --- |
| 담당자 | 강상민 |
| 브랜치 | `feature/ai-port-boundary` |
| PR 대상 | `dev` 원칙. 단, 현재 원격에 `dev`가 없으면 `master` 기준 상태를 기록하고 Lead 확인 필요 |
| 관련 F-ID | F-02, F-14, F-15 |
| 기준 문서 | `00_개발_일정_총괄표.md`, `07_요구사항_정의서.md` v3.1, `25_기능_명세서.md`, `04_API_명세서.md` |
| 해당 경로 | `src/main/java/com/qtai/domain/ai/**` |
| 작업 유형 | AI Port 설계 |

## 작업 전 확인

1. 별도 구현 GitHub 최신화 상태를 확인한다.
   - 원칙: `dev` 최신화
   - 현재 예외: 원격에 `dev` 브랜치가 없으면 `origin/master` 기준으로 기록한다.

2. 오늘 작업이 W1~W5 게이트 안인지 확인한다.
   - W1 Foundation Lock-in
   - 강상민 2026-05-19 작업: AI Port 설계
   - 완료 기준: 해설·시뮬레이터 생성 경로와 F-15 단발 Q&A 검증 흐름 분리

3. `07_요구사항_정의서.md` v3.1과 충돌 여부를 확인한다.
   - 해설·시뮬레이터는 사용자 요청 시 즉시 생성하지 않는다.
   - 배치 또는 관리자 트리거로만 생성한다.
   - F-15 Q&A는 단발성 사용자 요청만 허용한다.
   - 다중 턴, SSE, `/ai/sessions/**`는 만들지 않는다.

## 작업 목표

사용자 요청 경로와 배치/관리자 트리거 경로가 코드 레벨에서 섞이지 않도록 AI Port와 UseCase 경계를 정리한다.

이번 작업의 핵심은 "AI를 호출한다"가 아니라 "어떤 경로에서 어떤 AI 작업을 요청할 수 있는지"를 Interface 이름과 Command 구조로 명확히 분리하는 것이다.

## 설계 방향

### 1. 배치/관리자 트리거 전용 경로

`PreparedAiGenerationUseCase`

역할:
- 해설 생성 요청
- 시뮬레이터 생성 요청
- 관리자 재생성 요청
- 생성 작업 로그 생성 기준 제공

허용 호출자:
- 04:00 KST 배치
- 관리자 트리거
- 시스템 내부 작업

금지:
- 일반 사용자 API에서 직접 호출
- Today QT 조회 중 즉시 LLM 호출
- F-15 Q&A 요청 처리에 재사용

### 2. 사용자 Q&A 전용 경로

`FactQaUseCase`

역할:
- 사용자의 단발성 사실 기반 질문 처리
- 질문 차단/허용 판단 흐름 연결
- Q&A 응답 산출물과 검증 로그 연결

허용 호출자:
- `POST /api/v1/ai/qa-requests`
- Q&A 결과 조회 흐름

금지:
- 이전 질문 맥락 유지
- 다중 턴 세션
- SSE 스트리밍
- 해설/시뮬레이터 사전 생성 재사용

### 3. 공통 하위 Port

`LlmClientPort`
- 실제 LLM 호출 추상화
- 상위 UseCase가 요청 유형을 명시해서 호출

`AiValidationPolicyPort`
- 산출물 검증 정책 실행
- F-02/F-14/F-15 모두 검증 로그 모델과 연결 가능해야 함

`AiGenerationLogPort`
- `ai_generation_jobs`
- `ai_generated_assets`
- `ai_validation_logs`
- 저장 경계 담당

## 작업 순서

1. 현재 `domain.ai`의 UseCase/Port 이름과 책임을 확인한다.
2. 기존 `AiGenerationUseCase`가 모호하면 `PreparedAiGenerationUseCase`로 분리 또는 이름 변경한다.
3. 배치 생성 Command와 관리자 재생성 Command를 분리한다.
4. `FactQaUseCase`는 사용자 단발 Q&A 전용으로 유지한다.
5. 공통 Port는 하위 의존성으로만 두고, 사용자 API가 사전 생성 UseCase를 직접 호출하지 못하도록 경계를 명확히 한다.
6. 컴파일 가능한 수준으로 record/enum/import를 정리한다.
7. workflow/report에 검증 결과와 남은 리스크를 기록한다.

## 완료 기준

- [ ] 배치/관리자 트리거용 Interface가 사용자 Q&A Interface와 이름·Command 기준으로 분리되어 있다.
- [ ] 해설·시뮬레이터 생성 요청은 사용자 요청 경로에서 호출할 수 없는 구조로 표현되어 있다.
- [ ] F-15 Q&A는 `FactQaUseCase`로만 표현되어 있다.
- [ ] 금지 기능 이름이나 경로가 새로 추가되지 않았다.
- [ ] `./gradlew.bat test`가 통과한다.
- [ ] report에 검증 결과와 남은 리스크가 기록되어 있다.

## 검증 계획

```text
git status --short --branch
rg -n "AI 자유|자유 챗봇|다중 턴|SSE|/ai/sessions|RAG|ChromaDB|vector DB|Elasticsearch|Kafka|Kubernetes|Helm" src build.gradle settings.gradle
.\gradlew.bat test
```

## 예상 리스크

- 원격에 `dev` 브랜치가 없어 문서상 브랜치 전략과 실제 저장소 상태가 다르다.
- 이번 작업은 Interface 설계까지이며, JPA 저장 어댑터나 실제 LLM 호출 구현은 포함하지 않는다.
- 이름 변경이 발생하면 후속 구현 클래스에서 import 수정이 필요할 수 있다.
