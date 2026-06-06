# spring-modulith-example

Spring Modulith로 모듈러 모놀리스를 구성한 예시 프로젝트.

## 모듈 구성

```
com.example.shop
├── ShopApplication.java
├── order                              ← 큰 모듈: 레이어 구조
│   ├── OrderFacade.java               ← 공개 API: 동기 조회용 Facade (인터페이스)
│   ├── OrderDto.java                  ← 공개 조회 모델 (엔티티 비노출)
│   ├── OrderCompleted.java            ← 공개 이벤트 (모듈 API)
│   ├── presentation/OrderController
│   ├── application/OrderService, OrderFacadeImpl(구현은 은닉)
│   ├── domain/Order, OrderStatus, OrderRepository
│   └── infrastructure/OrderJpaRepository, OrderRepositoryImpl
└── notification                       ← 레이어 구조
    ├── NotificationFacade.java        ← 공개 API (인터페이스)
    ├── NotificationHistory.java       ← 공개 조회 모델
    ├── listener/OrderEventListener    ← 인바운드 어댑터 (이벤트 구독 + Facade 동기 조회)
    ├── application/NotificationService, NotificationFacadeImpl
    ├── domain/NotificationSender, NotificationRepository (인터페이스)
    └── infrastructure/LoggingNotificationSender, InMemoryNotificationRepository
```

- 모듈 간 통신
  - 상태 변경 전파: `OrderCompleted` 이벤트 (`@ApplicationModuleListener` + Event Publication Registry)
  - 동기 조회: `OrderFacade` (인터페이스 + DTO만 공개, 구현은 application 레이어에 은닉)
- ID 전략: 애플리케이션 생성 UUID v7 (uuid-creator) — INSERT 전 ID 확정, `Persistable` 구현으로 신규 여부 판단
- 경계 검증: `ModularityTests.verifyModularity()` — 위반 시 빌드 실패
- 모듈 단위 테스트: `NotificationModuleTests` (`@ApplicationModuleTest` + `Scenario`, 타 모듈 Facade는 `@MockitoBean`으로 모킹)

## 빌드 및 테스트

```bash
./gradlew clean build
```

## 동작 확인

```bash
# 주문 생성 (UUID v7 반환)
ORDER_ID=$(curl -s -X POST localhost:8080/orders -H "Content-Type: application/json" -d '{"productName": "키보드"}' | tr -d '"')

# 주문 조회
curl localhost:8080/orders/$ORDER_ID

# 주문 완료 → OrderCompleted 이벤트 발행 → notification 모듈이 알림 발송 (로그 확인)
curl -X POST localhost:8080/orders/$ORDER_ID/complete
```
