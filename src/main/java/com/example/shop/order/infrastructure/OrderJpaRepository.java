package com.example.shop.order.infrastructure;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shop.order.domain.Order;

interface OrderJpaRepository extends JpaRepository<Order, UUID> {
}
