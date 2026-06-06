package com.example.shop.order;

import java.util.List;
import java.util.UUID;

/**
 * order 모듈의 공개 API(Facade).
 * 다른 모듈은 이 인터페이스를 통해서만 주문을 동기 조회한다. 구현은 application 레이어에 은닉한다.
 */
public interface OrderFacade {

	OrderDto getOrder(UUID orderId);

	/**
	 * 벌크 조회. 루프 안에서 {@link #getOrder(UUID)}를 반복 호출(N+1)하지 않도록 제공한다.
	 */
	List<OrderDto> getOrders(List<UUID> orderIds);
}
