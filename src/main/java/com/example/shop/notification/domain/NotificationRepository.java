package com.example.shop.notification.domain;

import java.util.List;
import java.util.UUID;

import com.example.shop.notification.NotificationHistory;

/**
 * 저장소 추상화. 구현은 infrastructure 레이어에 둔다.
 */
public interface NotificationRepository {

	void save(UUID orderId, String type);

	List<NotificationHistory> findByOrderId(UUID orderId);
}
