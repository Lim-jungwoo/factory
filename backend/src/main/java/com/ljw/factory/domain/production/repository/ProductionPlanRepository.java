package com.ljw.factory.domain.production.repository;

import com.ljw.factory.domain.production.entity.ProductionPlan;
import com.ljw.factory.domain.production.entity.ProductionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionPlanRepository extends JpaRepository<ProductionPlan, Long> {

	long countByStatus(ProductionStatus status);
}
