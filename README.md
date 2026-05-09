# Java Spring Lab

Java와 Spring을 학습하면서 개념 정리, 예제 코드, 테스트를 함께 관리하는 멀티 모듈 Gradle 레포지토리입니다.

## Modules

| Module | Purpose |
| --- | --- |
| `java-basic` | Java 문법, 컬렉션, 예외, 제네릭, 람다 등 기본기 |
| `spring-core` | DI, Bean, AOP, 트랜잭션 기초 |
| `spring-data-jpa` | Entity, Repository, 연관관계, N+1, 트랜잭션 실습 |
| `playground` | 빠른 실험과 임시 샘플 코드 |
| `docs` | 개념 정리, 비교표, 트러블슈팅 기록 |

## Structure

```text
.
├── docs/
│   ├── java/
│   ├── spring/
│   ├── database/
│   └── troubleshooting/
├── java-basic/
├── spring-core/
├── spring-data-jpa/
└── playground/
```

## Commands

Gradle 설치 또는 wrapper 추가 후 아래 명령을 사용할 수 있습니다.

```bash
gradle test
gradle :java-basic:test
gradle :spring-core:bootRun
gradle :spring-data-jpa:bootRun
```

Gradle wrapper를 추가하려면 Gradle이 설치된 환경에서 실행합니다.

```bash
gradle wrapper --gradle-version 8.14.3
```

## Study Note Rule

- 모듈별 실습 요약은 각 모듈의 `README.md`에 적습니다.
- 깊이 있는 개념 정리는 `docs/` 아래에 주제별 문서로 분리합니다.
- 실습 코드는 가능한 한 테스트와 함께 작성합니다.
- 에러를 해결했다면 `docs/troubleshooting/`에 원인, 해결, 재발 방지 포인트를 남깁니다.
