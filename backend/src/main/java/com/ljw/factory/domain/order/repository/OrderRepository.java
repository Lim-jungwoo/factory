package com.ljw.factory.domain.order.repository;

import com.ljw.factory.domain.order.entity.OrderEntity;
import com.ljw.factory.domain.order.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

	long countByStatus(OrderStatus status);
}
