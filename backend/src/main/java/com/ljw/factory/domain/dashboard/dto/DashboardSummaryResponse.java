package com.ljw.factory.domain.dashboard.dto;

import java.util.List;

public record DashboardSummaryResponse(
	FactoryStatus factory,
	List<MetricCard> metrics
) {
	public record FactoryStatus(
		String name,
		String database,
		String backendStatus,
		String frontendStatus
	) {
	}

	public record MetricCard(
		String category,
		String description,
		long total,
		long active
	) {
	}
}
