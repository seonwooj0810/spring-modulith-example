package com.example.shop.order.infrastructure;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.example.shop.order.domain.Order;
import com.example.shop.order.domain.OrderRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
class OrderRepositoryImpl implements OrderRepository {

	private final OrderJpaRepository orderJpaRepository;

	@Override
	public Order save(Order order) {
		return orderJpaRepository.save(order);
	}

	@Override
	public Optional<Order> findById(UUID id) {
		return orderJpaRepository.findById(id);
	}

	@Override
	public List<Order> findAllByIds(List<UUID> ids) {
		return orderJpaRepository.findAllById(ids);
	}
}
