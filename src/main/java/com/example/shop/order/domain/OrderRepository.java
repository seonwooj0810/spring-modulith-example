package com.example.shop.order.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 도메인 레이어의 저장소 추상화. 구현은 infrastructure 레이어에 둔다.
 */
public interface OrderRepository {

	Order save(Order order);

	Optional<Order> findById(UUID id);

	List<Order> findAllByIds(List<UUID> ids);
}
