package com.example.shop.notification.infrastructure;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.stereotype.Repository;

import com.example.shop.notification.NotificationHistory;
import com.example.shop.notification.domain.NotificationRepository;

/**
 * 예시용 인메모리 구현. JPA로 교체해도 domain 인터페이스가 같으므로 외부 영향이 없다.
 */
@Repository
class InMemoryNotificationRepository implements NotificationRepository {

	private final Queue<NotificationHistory> histories = new ConcurrentLinkedQueue<>();

	@Override
	public void save(UUID orderId, String type) {
		histories.add(new NotificationHistory(orderId, type, LocalDateTime.now()));
	}

	@Override
	public List<NotificationHistory> findByOrderId(UUID orderId) {
		return histories.stream()
			.filter(history -> history.orderId().equals(orderId))
			.toList();
	}
}
