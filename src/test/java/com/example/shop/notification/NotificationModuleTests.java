package com.example.shop.notification;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.Scenario;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.example.shop.order.OrderCompleted;
import com.example.shop.order.OrderDto;
import com.example.shop.order.OrderFacade;

/**
 * notification 모듈만 부트스트랩하는 모듈 단위 통합 테스트.
 * order 모듈의 빈은 뜨지 않으므로, 동기 조회 의존(OrderFacade)은 모킹한다.
 */
@ApplicationModuleTest
class NotificationModuleTests {

	@Autowired
	NotificationFacade notificationFacade;

	@MockitoBean
	OrderFacade orderFacade;

	@Test
	void handlesOrderCompletedEvent(Scenario scenario) {
		UUID orderId = UUID.randomUUID();
		given(orderFacade.getOrder(orderId)).willReturn(new OrderDto(orderId, "키보드", "COMPLETED"));

		scenario.publish(new OrderCompleted(orderId))
			.andWaitForStateChange(() -> notificationFacade.findHistories(orderId), histories -> !histories.isEmpty())
			.andVerify(histories -> {
				assertThat(histories).hasSize(1);
				assertThat(histories.getFirst().type()).isEqualTo("ORDER_COMPLETED");
			});
	}
}
