package com.ljw.factory.domain.dashboard.service;

import com.ljw.factory.domain.dashboard.dto.DashboardSummaryResponse;
import com.ljw.factory.domain.inventory.repository.InventoryItemRepository;
import com.ljw.factory.domain.order.entity.OrderStatus;
import com.ljw.factory.domain.order.repository.OrderRepository;
import com.ljw.factory.domain.production.entity.ProductionStatus;
import com.ljw.factory.domain.production.repository.ProductionPlanRepository;
import com.ljw.factory.domain.shipping.entity.ShipmentStatus;
import com.ljw.factory.domain.shipping.repository.ShipmentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

	private final InventoryItemRepository inventoryItemRepository;
	private final OrderRepository orderRepository;
	private final ProductionPlanRepository productionPlanRepository;
	private final ShipmentRepository shipmentRepository;

	public DashboardService(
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

	public DashboardSummaryResponse getSummary() {
		return new DashboardSummaryResponse(
			new DashboardSummaryResponse.FactoryStatus(
				"Factory Management Platform",
				"PostgreSQL",
				"RUNNING",
				"READY"
			),
			List.of(
				new DashboardSummaryResponse.MetricCard(
					"Inventory",
					"재고 품목 및 안전재고 기준 현황",
					inventoryItemRepository.count(),
					inventoryItemRepository.findAll().stream()
						.filter(item -> item.getQuantity() != null && item.getSafetyStock() != null)
						.filter(item -> item.getQuantity() <= item.getSafetyStock())
						.count()
				),
				new DashboardSummaryResponse.MetricCard(
					"Orders",
					"접수된 주문과 진행 중인 작업",
					orderRepository.count(),
					orderRepository.countByStatus(OrderStatus.IN_PROGRESS)
				),
				new DashboardSummaryResponse.MetricCard(
					"Production",
					"생산 계획 및 현재 가동 라인",
					productionPlanRepository.count(),
					productionPlanRepository.countByStatus(ProductionStatus.RUNNING)
				),
				new DashboardSummaryResponse.MetricCard(
					"Shipping",
					"출하 준비 및 배송 중 상태",
					shipmentRepository.count(),
					shipmentRepository.countByStatus(ShipmentStatus.IN_TRANSIT)
				)
			)
		);
	}
}
