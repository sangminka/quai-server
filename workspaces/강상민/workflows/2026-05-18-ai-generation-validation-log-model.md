# Workflow - 2026-05-18 ai-generation-validation-log-model

| 항목 | 내용 |
| --- | --- |
| 담당자 | 강상민 |
| 작업 폴더 | `C:\workspace\team\quai-server` |
| 문서 폴더 | `C:\workspace\team\2nd-Team-Project` |
| 관련 F-ID | F-02, F-14, F-15 |
| 작업 범위 | AI 생성 작업, AI 산출물, AI 검증 로그 도메인 모델 정리 |

## 기준 문서 색인

| 우선순위 | 문서 | 이번 작업에서 쓰는 부분 |
| --- | --- | --- |
| P0 | `개발자별_일정표/강상민_공식일정표.md` | 2026-05-18 작업: AI 생성/검증 로그 모델 정리 |
| P0 | `02_ERD_문서.md` | `ai_generation_jobs`, `ai_generated_assets`, `ai_validation_logs` 컬럼과 enum |
| P0 | `04_API_명세서.md` | AI asset/result/reviewer enum 통일 기준 |
| P0 | `07_요구사항_정의서.md` | F-02, F-14, F-15의 검증 통과 산출물만 노출하는 정책 |
| P1 | `25_기능_명세서.md` | `domain.ai` 구현 단위와 시스템/관리자 API 경계 |
| P2 | `18_코드_품질_게이트.md` | 금지 기능, 품질 게이트, 추후 테스트 기준 |

## 작업 목표

문서 전체를 구현하지 않고, 현재 `domain.ai`의 순수 도메인 모델을 ERD/API enum 기준에 맞춘다. 이번 작업은 DB/JPA 매핑, 컨트롤러, 외부 LLM 호출 구현까지 확장하지 않는다.

## 작업 순서

1. 현재 AI 도메인 모델과 enum을 ERD 기준과 비교한다.
2. `AiGenerationJob`을 `jobType`, `targetType`, `targetId`, `promptVersionId`, `QUEUED` 기준으로 정리한다.
3. `AiGeneratedAsset`을 `payloadJson`, `targetType`, `targetId`, `VALIDATING` 기준으로 정리한다.
4. `AiValidationLog`를 `result`, `layer`, `reviewerType`, `checklistVersionId` 기준으로 정리한다.
5. 영향을 받는 application/api port record를 컴파일 가능한 수준으로 맞춘다.
6. `./gradlew test`로 현재 범위의 회귀를 확인한다.

## 범위 제외

- JPA Entity, Repository, DB migration 작성
- `/api/v1/**` 컨트롤러 구현
- 실제 LLM client 구현
- 관리자 승인/반려 화면 또는 API 구현
- AI 자유 챗봇, SSE, RAG, vector DB 등 금지 기능

## 검증 계획

- `./gradlew test`
- 필요 시 후속 작업에서 도메인 모델 단위 테스트 추가

## 예상 리스크

- 현재 프로젝트는 Git 저장소로 인식되지 않아 브랜치/PR 검증은 이 폴더 안에서 바로 수행할 수 없다.
- 원본 문서 일부는 인코딩이 깨진 상태로 보이나, `02`, `04`, `07`, `25`의 필요한 기준은 `rg`와 UTF-8 line read로 확인했다.
