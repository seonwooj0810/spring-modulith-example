package com.example.shop.notification.domain;

/**
 * 발송 추상화. 구현(푸시/이메일/SMS)은 infrastructure 레이어에 둔다.
 */
public interface NotificationSender {

	void send(String message);
}
