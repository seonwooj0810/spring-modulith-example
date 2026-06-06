package com.example.shop.order.presentation;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shop.order.OrderDto;
import com.example.shop.order.OrderFacade;
import com.example.shop.order.application.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
class OrderController {

	private final OrderService orderService;
	private final OrderFacade orderFacade;

	@PostMapping
	public UUID create(@RequestBody CreateOrderRequest request) {
		return orderService.create(request.productName());
	}

	@GetMapping("/{orderId}")
	public OrderDto get(@PathVariable UUID orderId) {
		return orderFacade.getOrder(orderId);
	}

	@PostMapping("/{orderId}/complete")
	public void complete(@PathVariable UUID orderId) {
		orderService.complete(orderId);
	}

	record CreateOrderRequest(String productName) {
	}
}
