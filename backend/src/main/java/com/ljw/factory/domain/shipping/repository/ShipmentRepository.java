package com.ljw.factory.domain.shipping.repository;

import com.ljw.factory.domain.shipping.entity.Shipment;
import com.ljw.factory.domain.shipping.entity.ShipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

	long countByStatus(ShipmentStatus status);
}
