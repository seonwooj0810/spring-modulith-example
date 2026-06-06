package com.example.shop.notification.listener;

import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import com.example.shop.notification.application.NotificationService;
import com.example.shop.order.OrderCompleted;
import com.example.shop.order.OrderDto;
import com.example.shop.order.OrderFacade;

import lombok.RequiredArgsConstructor;

/**
 * 인바운드 어댑터 레이어. order 모듈의 이벤트를 받아 application 레이어로 위임한다.
 */
@Component
@RequiredArgsConstructor
class OrderEventListener {

	private final NotificationService notificationService;
	private final OrderFacade orderFacade;

	@ApplicationModuleListener
	void on(OrderCompleted event) {
		OrderDto order = orderFacade.getOrder(event.orderId());
		notificationService.notifyOrderCompleted(order.orderId(), order.productName());
	}
}
