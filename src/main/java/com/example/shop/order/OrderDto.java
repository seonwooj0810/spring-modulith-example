package com.example.shop.order;

import java.util.UUID;

/**
 * 공개 조회 모델. JPA 엔티티({@code Order})를 직접 노출하지 않기 위한 불변 DTO.
 * 내부 타입(OrderStatus)에 결합되지 않도록 status는 문자열로 노출한다.
 */
public record OrderDto(
	UUID orderId,
	String productName,
	String status
) {
}
