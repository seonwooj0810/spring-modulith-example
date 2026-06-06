package com.example.shop.notification;

import java.util.List;
import java.util.UUID;

/**
 * notification 모듈의 공개 API(Facade).
 * 다른 모듈은 이 인터페이스를 통해서만 알림 이력을 조회한다.
 */
public interface NotificationFacade {

	List<NotificationHistory> findHistories(UUID orderId);
}
