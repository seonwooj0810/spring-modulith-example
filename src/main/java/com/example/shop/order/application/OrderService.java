package com.example.shop.order.application;

import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.shop.order.OrderCompleted;
import com.example.shop.order.domain.Order;
import com.example.shop.order.domain.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepository orderRepository;
	private final ApplicationEventPublisher eventPublisher;

	@Transactional
	public UUID create(String productName) {
		Order order = orderRepository.save(new Order(productName));
		return order.getId();
	}

	@Transactional
	public void complete(UUID orderId) {
		Order order = orderRepository.findById(orderId)
			.orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다. id=" + orderId));
		order.complete();
		eventPublisher.publishEvent(new OrderCompleted(order.getId()));
	}
}
