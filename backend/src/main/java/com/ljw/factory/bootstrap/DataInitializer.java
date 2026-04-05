package com.ljw.factory.bootstrap;

import com.ljw.factory.domain.inventory.entity.InventoryItem;
import com.ljw.factory.domain.inventory.repository.InventoryItemRepository;
import com.ljw.factory.domain.order.entity.OrderEntity;
import com.ljw.factory.domain.order.entity.OrderStatus;
import com.ljw.factory.domain.order.repository.OrderRepository;
import com.ljw.factory.domain.production.entity.ProductionPlan;
import com.ljw.factory.domain.production.entity.ProductionStatus;
import com.ljw.factory.domain.production.repository.ProductionPlanRepository;
import com.ljw.factory.domain.shipping.entity.Shipment;
import com.ljw.factory.domain.shipping.entity.ShipmentStatus;
import com.ljw.factory.domain.shipping.repository.ShipmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

	private final InventoryItemRepository inventoryItemRepository;
	private final OrderRepository orderRepository;
	private final ProductionPlanRepository productionPlanRepository;
	private final ShipmentRepository shipmentRepository;

	public DataInitializer(
		InventoryItemRepository inventoryItemRepository,
		OrderRepository orderRepository,
		ProductionPlanRepository productionPlanRepository,
		ShipmentRepository shipmentRepository
	) {
		this.inventoryItemRepository = inventoryItemRepository;
		this.orderRepository = orderRepository;
		this.productionPlanRepository = productionPlanRepository;
		this.shipmentRepository = shipmentRepository;
	}

	@Override
	public void run(String... args) {
		if (inventoryItemRepository.count() == 0) {
			inventoryItemRepository.save(InventoryItem.builder()
				.sku("RM-STEEL-001")
				.itemName("Steel Coil")
				.quantity(120)
				.safetyStock(150)
				.build());
			inventoryItemRepository.save(InventoryItem.builder()
				.sku("FG-MOTOR-010")
				.itemName("Motor Assembly")
				.quantity(42)
				.safetyStock(30)
				.build());
		}

		if (orderRepository.count() == 0) {
			orderRepository.save(OrderEntity.builder()
				.orderNumber("SO-2026-0001")
				.customerName("Daehan Mobility")
				.status(OrderStatus.IN_PROGRESS)
				.build());
			orderRepository.save(OrderEntity.builder()
				.orderNumber("SO-2026-0002")
				.customerName("Seoul Robotics")
				.status(OrderStatus.RECEIVED)
				.build());
		}

		if (productionPlanRepository.count() == 0) {
			productionPlanRepository.save(ProductionPlan.builder()
				.lineName("Line A")
				.productName("Motor Assembly")
				.targetQuantity(300)
				.status(ProductionStatus.RUNNING)
				.build());
			productionPlanRepository.save(ProductionPlan.builder()
				.lineName("Line B")
				.productName("Control Unit")
				.targetQuantity(180)
				.status(ProductionStatus.PLANNED)
				.build());
		}

		if (shipmentRepository.count() == 0) {
			shipmentRepository.save(Shipment.builder()
				.shipmentNumber("SH-2026-0101")
				.destination("Busan Distribution Center")
				.status(ShipmentStatus.READY)
				.build());
			shipmentRepository.save(Shipment.builder()
				.shipmentNumber("SH-2026-0102")
				.destination("Incheon Port")
				.status(ShipmentStatus.IN_TRANSIT)
				.build());
		}
	}
}
