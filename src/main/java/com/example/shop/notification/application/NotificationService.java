package com.example.shop.notification.application;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.shop.notification.domain.NotificationRepository;
import com.example.shop.notification.domain.NotificationSender;

import lombok.RequiredArgsConstructor;

/**
 * 알림 발송 유스케이스. 레이어 간 참조를 위해 public이지만,
 * 하위 패키지에 있으므로 다른 모듈에서는 접근할 수 없다 (verify()가 차단).
 */
@Service
@RequiredArgsConstructor
public class NotificationService {

	private final NotificationSender sender;
	private final NotificationRepository repository;

	public void notifyOrderCompleted(UUID orderId, String productName) {
		sender.send("주문이 완료되었습니다. 주문번호: %s, 상품명: %s".formatted(orderId, productName));
		repository.save(orderId, "ORDER_COMPLETED");
	}
}
