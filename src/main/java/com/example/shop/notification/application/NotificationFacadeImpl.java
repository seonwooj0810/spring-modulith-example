package com.example.shop.notification.application;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.example.shop.notification.NotificationFacade;
import com.example.shop.notification.NotificationHistory;
import com.example.shop.notification.domain.NotificationRepository;

import lombok.RequiredArgsConstructor;

/**
 * Facade 구현. 위임만 담당하고 비즈니스 로직은 두지 않는다.
 */
@Component
@RequiredArgsConstructor
class NotificationFacadeImpl implements NotificationFacade {

	private final NotificationRepository repository;

	@Override
	public List<NotificationHistory> findHistories(UUID orderId) {
		return repository.findByOrderId(orderId);
	}
}
