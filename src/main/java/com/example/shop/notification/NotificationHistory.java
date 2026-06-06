package com.example.shop.notification;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 공개 조회 모델. 외부 모듈에 노출해도 안전한 형태로 정의한다.
 */
public record NotificationHistory(
	UUID orderId,
	String type,
	LocalDateTime sentAt
) {
}
