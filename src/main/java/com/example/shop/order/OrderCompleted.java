package com.example.shop.order;

import java.util.UUID;

/**
 * order 모듈의 공개 이벤트.
 * 모듈 최상위 패키지에 있으므로 다른 모듈이 구독할 수 있다.
 */
public record OrderCompleted(UUID orderId) {
}
