package com.example.shop.notification.infrastructure;

import org.springframework.stereotype.Component;

import com.example.shop.notification.domain.NotificationSender;

import lombok.extern.slf4j.Slf4j;

/**
 * 예시용 로깅 구현. 실제로는 푸시/이메일/SMS 클라이언트를 호출한다.
 */
@Slf4j
@Component
class LoggingNotificationSender implements NotificationSender {

	@Override
	public void send(String message) {
		log.info("알림 발송: {}", message);
	}
}
