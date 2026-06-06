package com.example.shop.order.application;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.shop.order.OrderDto;
import com.example.shop.order.OrderFacade;
import com.example.shop.order.domain.Order;
import com.example.shop.order.domain.OrderRepository;

import lombok.RequiredArgsConstructor;

/**
 * Facade 구현. 위임 + 엔티티 → DTO 변환만 담당하고 비즈니스 로직은 두지 않는다.
 * 하위 패키지에 있으므로 다른 모듈에서는 보이지 않는다.
 */
@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
class OrderFacadeImpl implements OrderFacade {

	private final OrderRepository orderRepository;

	@Override
	public OrderDto getOrder(UUID orderId) {
		Order order = orderRepository.findById(orderId)
			.orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다. id=" + orderId));
		return toDto(order);
	}

	@Override
	public List<OrderDto> getOrders(List<UUID> orderIds) {
		return orderRepository.findAllByIds(orderIds).stream()
			.map(this::toDto)
			.toList();
	}

	private OrderDto toDto(Order order) {
		return new OrderDto(order.getId(), order.getProductName(), order.getStatus().name());
	}
}
