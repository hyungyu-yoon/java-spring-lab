# java-basic

Java 21 기준으로 Java를 깊게 학습하고 테스트 코드로 검증하는 모듈입니다.

## Goal

- Java 문법, 표준 라이브러리, 객체지향, 함수형 스타일, 동시성, JVM 기초를 체계적으로 익힙니다.
- 각 주제는 작은 예제 클래스와 JUnit 테스트로 실습합니다.
- Spring, JPA, 서버 개발을 제대로 이해하기 위한 Java 기반을 만듭니다.
- 단순 사용법을 넘어서 동작 원리, 장단점, 실무에서의 선택 기준까지 정리합니다.

## Practice Rule

- 개념 하나당 가능한 한 작은 예제 클래스를 만듭니다.
- 실습 결과는 `src/test/java`의 테스트로 검증합니다.
- 단순 출력 확인보다 `assertEquals`, `assertThrows`, `assertAll` 같은 검증 코드를 우선합니다.
- Java 21에서 권장되는 문법을 우선 사용하되, 기존 코드에서 자주 만나는 문법도 함께 비교합니다.
- 언어 기능은 "언제 쓰는가", "언제 피하는가", "어떤 문제가 생길 수 있는가"까지 기록합니다.
- 각 Step의 주요 개념과 면접 질문은 README에 직접 쌓지 않고, 해당 Step을 학습하는 패키지의 별도 문서에 관리합니다.
- Step별 학습 문서에는 주요 개념, 면접 질문, 실습 목록, 실습 후 정리 내용을 포함합니다.

## Learning Phases

| Phase | Goal | Topics |
| --- | --- | --- |
| 1. Java Core | 언어의 기본 문법과 객체 모델 이해 | 타입, 문자열, 제어문, 메서드, 클래스, 객체, 접근 제어 |
| 2. Object Modeling | 좋은 객체 설계와 값 모델링 | 불변 객체, record, enum, equals/hashCode, 상속과 조합 |
| 3. Standard Library | 자주 쓰는 표준 API 숙달 | 컬렉션, 날짜/시간, 숫자, 정규식, I/O, 리소스 |
| 4. Error Handling | 실패를 명확하게 표현하고 테스트 | 예외, try-with-resources, custom exception, validation |
| 5. Type System | 타입 안정성과 추상화 이해 | 제네릭, wildcard, bounded type, sealed type |
| 6. Functional Java | 선언형 데이터 처리 | 람다, 함수형 인터페이스, Stream, Optional |
| 7. Modern Java 21 | 최신 언어 기능 활용 | enhanced switch, pattern matching, record pattern, virtual threads |
| 8. Concurrency | 병렬성과 공유 상태 이해 | Thread, ExecutorService, synchronized, volatile, atomic, CompletableFuture |
| 9. JVM Fundamentals | Java 코드가 실행되는 원리 이해 | stack/heap, GC, class loading, bytecode, JIT |
| 10. Tooling and Quality | 실무형 Java 개발 습관 | JUnit 5, Gradle, logging, debugging, profiling, refactoring |

## Curriculum

| Step | Topic | Key Points | Practice Ideas |
| --- | --- | --- | --- |
| 01 | 개발 환경과 프로젝트 구조 | JDK 21, Gradle 멀티 모듈, main/test 소스셋, 패키지 | `Greeting` 예제로 테스트 실행 흐름 확인 |
| 02 | 기본 타입 | primitive type, wrapper type, casting, overflow, autoboxing | 정수 overflow, `Integer` 캐싱, 타입 변환 테스트 |
| 03 | 문자열 | `String`, immutability, text block, formatting, `StringBuilder` | 문자열 정규화, text block 비교, 반복 연결 성능 비교 |
| 04 | 숫자 처리 | `BigDecimal`, rounding, precision, `Math`, `Random` | 금액 계산, 반올림 정책, double 오차 확인 |
| 05 | 연산자와 제어문 | 산술/비교/논리 연산자, `if`, loop, enhanced switch | 점수 등급 계산, 주문 상태 분기, 반복문 리팩터링 |
| 06 | 메서드와 값 전달 | method signature, overload, varargs, pass-by-value | 계산기 메서드 분리, overload 우선순위 확인 |
| 07 | 패키지와 접근 제어 | package, import, `public`, `protected`, package-private, `private` | 접근 가능한 API와 내부 구현 분리 |
| 08 | 클래스와 객체 | class, field, constructor, method, static, final | `Money`, `User`, `Order` 같은 작은 도메인 객체 만들기 |
| 09 | Object 기본 메서드 | `toString`, `equals`, `hashCode`, `getClass`, `clone` 주의점 | 객체 비교, 로그 출력용 문자열, hash collection 동작 확인 |
| 10 | 불변 객체와 record | immutable object, defensive copy, `record`, compact constructor | 좌표, 회원 가입 요청, 기간 값 객체 검증 |
| 11 | 객체지향 모델링 | encapsulation, inheritance, composition, polymorphism | 할인 정책 인터페이스, 상속보다 조합으로 개선 |
| 12 | nested class | static nested class, inner class, local class, anonymous class | builder, callback, 테스트용 익명 구현체 |
| 13 | enum | enum constant, field/method, `EnumMap`, state modeling | 주문 상태, 회원 등급, 권한 타입 구현 |
| 14 | 배열과 컬렉션 | array, `List`, `Set`, `Map`, iteration, collection factory | 중복 제거, 빈도수 계산, 불변 컬렉션 비교 |
| 15 | 정렬과 비교 | `Comparable`, `Comparator`, natural ordering, multiple sort keys | 이름/나이/가입일 기준 정렬 |
| 16 | 예외 처리 | checked/unchecked exception, `try-catch`, `try-with-resources`, custom exception | 입력 검증 실패, 파일 리소스 처리, 도메인 예외 만들기 |
| 17 | 제네릭 | type parameter, bounded type, wildcard, generic method, type erasure | 타입 안전한 저장소, 숫자 합계 유틸, 공변/반공변 비교 |
| 18 | 람다와 함수형 인터페이스 | lambda, method reference, `Predicate`, `Function`, `Consumer`, `Supplier` | 필터 조건 조합, 변환 함수 주입, 콜백 스타일 실습 |
| 19 | Stream API | map/filter/reduce, collect, grouping, partitioning, parallel stream 주의점 | 주문 합계, 카테고리별 그룹핑, 통계 계산 |
| 20 | Optional | null 처리, `map`, `flatMap`, `orElse`, `orElseGet`, `orElseThrow` | 사용자 조회 결과 처리, 기본값 생성 비용 비교 |
| 21 | 날짜와 시간 | `LocalDate`, `LocalDateTime`, `ZonedDateTime`, `Instant`, `Duration`, `Period`, formatter | 만료일 계산, 기간 검증, 타임존 변환 |
| 22 | 정규식과 텍스트 처리 | `Pattern`, `Matcher`, split, replace, unicode | 이메일 형식 검증, 로그 라인 파싱 |
| 23 | I/O와 파일 | `Path`, `Files`, charset, stream, resource loading | 텍스트 파일 읽기, CSV 비슷한 데이터 파싱 |
| 24 | annotation | built-in annotation, custom annotation, retention, target | 검증용 애너테이션 정의, 런타임 조회 |
| 25 | reflection | `Class`, constructor/method/field lookup, access control, framework usage | 객체 정보 출력, 간단한 mapper 만들기 |
| 26 | sealed type | sealed class/interface, permits, exhaustive switch | 결제 결과, 명령 처리 결과, 에러 모델링 |
| 27 | pattern matching | `instanceof` pattern, switch pattern, record pattern | 타입별 메시지 처리, sealed hierarchy 분기 |
| 28 | module system | `module-info.java`, exports, requires, unnamed module | 작은 모듈 분리 실험, 접근 제한 확인 |
| 29 | 동시성 기초 | `Thread`, `Runnable`, `ExecutorService`, shared state, race condition | 카운터 경쟁 상태, executor로 작업 분배 |
| 30 | 동기화와 메모리 가시성 | `synchronized`, `volatile`, happens-before, immutable sharing | visibility 문제 재현, synchronized counter |
| 31 | concurrent utilities | `AtomicInteger`, lock, concurrent collection, latch, semaphore | atomic counter, 작업 완료 대기, 동시 Map 업데이트 |
| 32 | CompletableFuture | async task, callback, composition, exception handling | 외부 API 호출 흉내, 병렬 조회 결과 합치기 |
| 33 | Virtual Threads | Java 21 virtual thread, blocking task, executor 비교, thread-local 주의점 | 플랫폼 스레드와 virtual thread 처리량 비교 |
| 34 | JVM 메모리 모델 | stack, heap, metaspace, object lifecycle, GC root | 객체 생성과 참조 해제, 간단한 메모리 관찰 |
| 35 | class loading과 bytecode | class loader, initialization order, bytecode, JIT 개념 | static 초기화 순서, `javap`로 bytecode 보기 |
| 36 | logging과 debugging | logging level, structured message, breakpoint, stack trace reading | 예외 로그 읽기, 디버깅으로 흐름 추적 |
| 37 | 테스트 기초 | JUnit 5 lifecycle, assertion, parameterized test, nested test | 계산기/검증기 테스트를 다양한 입력으로 확장 |
| 38 | Gradle과 의존성 | task, dependency scope, test runtime, wrapper, multi-module | 테스트 의존성 분리, 모듈별 task 실행 |
| 39 | 성능과 프로파일링 기초 | benchmark 주의점, allocation, big-O, JFR/JMC 개념 | 컬렉션 조회 성능 비교, 불필요한 객체 생성 줄이기 |
| 40 | 리팩터링 실습 | 작은 메서드, 중복 제거, 의도 드러내는 이름, 테스트 보호 | 절차형 코드를 객체/함수형 스타일로 개선 |

## Step Document Rule

각 Step의 상세 학습 내용은 이 README에 직접 추가하지 않고, 해당 주제를 실습하는 패키지의 `README.md`에 작성합니다.

예를 들어 기본 타입을 학습한다면 아래처럼 관리합니다.

```text
src/main/java/dev/learning/javabasic/basics/
└── README.md

src/test/java/dev/learning/javabasic/basics/
└── PrimitiveTypesTest.java
```

Step별 문서는 아래 항목을 포함합니다.

- 주요 개념: 학습 전에 반드시 알아야 할 개념을 10개 이내로 정리합니다.
- 면접 질문: 해당 Step에서 면접에 나올 만한 질문을 10개 이내로 정리합니다.
- 실습 목록: 작성한 예제 클래스와 테스트 클래스를 연결해서 기록합니다.
- 학습 정리: 실습 후 알게 된 점, 헷갈린 점, 주의할 점을 짧게 기록합니다.

## Master Checklist

### Language Essentials

- [ ] primitive type과 wrapper type의 차이를 설명할 수 있다.
- [ ] casting, numeric promotion, overflow를 테스트로 확인할 수 있다.
- [ ] `String`의 불변성과 문자열 연결 비용을 설명할 수 있다.
- [ ] `BigDecimal`을 돈 계산에 안전하게 사용할 수 있다.
- [ ] `if`, loop, switch expression을 상황에 맞게 선택할 수 있다.
- [ ] Java가 pass-by-value라는 사실을 객체 참조 예제로 설명할 수 있다.
- [ ] `final`을 변수, 필드, 메서드, 클래스에 사용할 때의 의미를 구분할 수 있다.
- [ ] 접근 제어자를 이용해 공개 API와 내부 구현을 분리할 수 있다.

### Object Modeling

- [ ] 생성자와 정적 팩터리 메서드의 장단점을 비교할 수 있다.
- [ ] 불변 객체를 만들고 defensive copy가 필요한 상황을 설명할 수 있다.
- [ ] `record`가 적합한 경우와 부적합한 경우를 구분할 수 있다.
- [ ] `equals`와 `hashCode` 계약을 지키는 객체를 만들 수 있다.
- [ ] `Comparable`과 `Comparator`를 사용해 정렬 기준을 분리할 수 있다.
- [ ] 상속보다 조합이 나은 상황을 예제로 설명할 수 있다.
- [ ] `enum`으로 상태와 정책을 모델링할 수 있다.
- [ ] nested class와 anonymous class를 읽고 필요한 경우 작성할 수 있다.

### Standard Library

- [ ] `List`, `Set`, `Map`의 특성과 성능 차이를 설명할 수 있다.
- [ ] `List.of`, `Set.of`, `Map.of`, `copyOf`로 불변 컬렉션을 만들 수 있다.
- [ ] `LocalDate`, `Instant`, `ZonedDateTime`의 용도를 구분할 수 있다.
- [ ] `Duration`과 `Period`의 차이를 설명할 수 있다.
- [ ] `Pattern`과 `Matcher`로 정규식 기반 검증과 파싱을 할 수 있다.
- [ ] `Path`와 `Files`로 파일을 안전하게 읽고 쓸 수 있다.
- [ ] charset 문제를 인식하고 명시적으로 처리할 수 있다.
- [ ] classpath resource와 filesystem path의 차이를 설명할 수 있다.

### Error Handling

- [ ] checked exception과 unchecked exception의 차이를 설명할 수 있다.
- [ ] `try-with-resources`로 리소스를 안전하게 닫을 수 있다.
- [ ] 도메인 예외를 만들고 테스트할 수 있다.
- [ ] 예외를 삼키지 않고 의미 있는 메시지와 원인을 남길 수 있다.
- [ ] validation 실패를 예외, 결과 타입, Optional 중 무엇으로 표현할지 판단할 수 있다.

### Type System and Modern Java

- [ ] 제네릭 타입, 제네릭 메서드, bounded type을 작성할 수 있다.
- [ ] wildcard의 `extends`와 `super`를 구분할 수 있다.
- [ ] type erasure 때문에 생기는 제약을 설명할 수 있다.
- [ ] sealed class/interface로 닫힌 타입 계층을 설계할 수 있다.
- [ ] pattern matching으로 타입 분기를 안전하게 작성할 수 있다.
- [ ] enhanced switch를 expression으로 사용할 수 있다.
- [ ] annotation의 retention과 target을 설명할 수 있다.
- [ ] reflection이 프레임워크에서 왜 쓰이는지 설명할 수 있다.
- [ ] Java module system의 `requires`와 `exports`를 이해한다.

### Functional Java

- [ ] 람다와 메서드 참조를 읽고 작성할 수 있다.
- [ ] 주요 함수형 인터페이스 `Predicate`, `Function`, `Consumer`, `Supplier`를 사용할 수 있다.
- [ ] Stream의 중간 연산과 최종 연산을 구분할 수 있다.
- [ ] `map`, `flatMap`, `filter`, `reduce`, `collect`를 사용할 수 있다.
- [ ] grouping, partitioning, joining collector를 사용할 수 있다.
- [ ] Optional을 반환 타입에서 안전하게 사용할 수 있다.
- [ ] `orElse`와 `orElseGet`의 차이를 설명할 수 있다.
- [ ] parallel stream을 무조건 쓰면 안 되는 이유를 설명할 수 있다.

### Concurrency

- [ ] Thread와 ExecutorService의 차이를 설명할 수 있다.
- [ ] race condition을 재현하고 해결할 수 있다.
- [ ] `synchronized`와 `volatile`의 차이를 설명할 수 있다.
- [ ] atomic class와 concurrent collection을 사용할 수 있다.
- [ ] `CountDownLatch`, `Semaphore`, lock의 기본 용도를 설명할 수 있다.
- [ ] CompletableFuture로 비동기 작업을 조합할 수 있다.
- [ ] 예외가 비동기 체인에서 어떻게 전달되는지 테스트할 수 있다.
- [ ] Java 21 virtual thread가 적합한 작업과 부적합한 작업을 구분할 수 있다.

### JVM and Runtime

- [ ] stack, heap, metaspace의 역할을 설명할 수 있다.
- [ ] 객체가 생성되고 GC 대상이 되는 흐름을 설명할 수 있다.
- [ ] GC가 왜 stop-the-world를 만들 수 있는지 이해한다.
- [ ] class loading과 static 초기화 순서를 설명할 수 있다.
- [ ] bytecode와 JIT 컴파일의 역할을 설명할 수 있다.
- [ ] stack trace를 읽고 실패 위치와 원인을 찾을 수 있다.
- [ ] 기본적인 JVM 옵션과 system property를 구분할 수 있다.

### Tooling and Quality

- [ ] JUnit 5로 단위 테스트, parameterized test, nested test를 작성할 수 있다.
- [ ] Gradle task와 dependency scope를 설명할 수 있다.
- [ ] 테스트 런타임 의존성 문제를 진단할 수 있다.
- [ ] 로그 레벨을 구분하고 예외 로그를 남길 수 있다.
- [ ] 디버거로 변수, 호출 스택, 조건부 breakpoint를 확인할 수 있다.
- [ ] 간단한 성능 측정에서 warm-up과 dead code elimination 문제를 인식할 수 있다.
- [ ] 리팩터링 전후 동작을 테스트로 보호할 수 있다.

## Suggested Package Layout

```text
src/main/java/dev/learning/javabasic/
├── basics/
├── controlflow/
├── object/
├── collections/
├── exceptions/
├── generics/
├── functional/
├── time/
├── io/
├── modernjava/
├── concurrency/
├── jvm/
└── tooling/
```

테스트 패키지는 main 패키지와 같은 구조를 사용합니다.

```text
src/test/java/dev/learning/javabasic/
├── basics/
├── controlflow/
├── object/
├── collections/
├── exceptions/
├── generics/
├── functional/
├── time/
├── io/
├── modernjava/
├── concurrency/
├── jvm/
└── tooling/
```

## First Milestone

1. `basics`: 타입, 문자열, 숫자, 연산자 실습
2. `controlflow`: 조건문, 반복문, switch expression 실습
3. `object`: 클래스, 생성자, 접근 제어, 불변 객체, record 실습
4. `collections`: List, Set, Map, equals/hashCode, 정렬 실습
5. `exceptions`: 예외 설계와 테스트 실습

위 5개 주제를 먼저 끝낸 뒤 제네릭, 람다, 스트림, 최신 Java 21 기능으로 넘어갑니다.

## Commands

```bash
./gradlew :java-basic:test
```
