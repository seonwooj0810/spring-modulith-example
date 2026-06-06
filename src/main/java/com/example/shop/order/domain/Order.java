package com.example.shop.order.domain;

import java.util.UUID;

import org.springframework.data.domain.Persistable;

import com.github.f4b6a3.uuid.UuidCreator;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * PK는 애플리케이션에서 생성하는 UUID v7 — 시간순 정렬이 가능해 인덱스 파편화가 적고,
 * INSERT 전에 ID가 확정되므로 이벤트 발행 등에 유리하다.
 *
 * 직접 할당 ID는 Spring Data JPA가 신규 엔티티 여부를 판단할 수 없어 save() 시
 * 불필요한 SELECT(merge)가 발생하므로 {@link Persistable}을 구현해 isNew를 직접 알려준다.
 * Lombok의 @Getter가 getId()와 isNew()를 생성해 Persistable 구현을 충족한다.
 */
@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order implements Persistable<UUID> {

	@Id
	private UUID id;

	private String productName;

	@Enumerated(EnumType.STRING)
	private OrderStatus status;

	@Transient
	private boolean isNew = true;

	public Order(String productName) {
		this.id = UuidCreator.getTimeOrderedEpoch();	// UUID v7
		this.productName = productName;
		this.status = OrderStatus.CREATED;
	}

	public void complete() {
		if (status == OrderStatus.COMPLETED) {
			throw new IllegalStateException("이미 완료된 주문입니다. id=" + id);
		}
		this.status = OrderStatus.COMPLETED;
	}

	@PostPersist
	@PostLoad
	void markNotNew() {
		this.isNew = false;
	}
}
