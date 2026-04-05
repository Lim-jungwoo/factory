package com.ljw.factory.domain.dashboard.controller;

import com.ljw.factory.common.api.ApiResponse;
import com.ljw.factory.domain.dashboard.dto.DashboardSummaryResponse;
import com.ljw.factory.domain.dashboard.service.DashboardService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping("/health")
	public ApiResponse<Map<String, String>> health() {
		return ApiResponse.ok(
			"Factory backend is running",
			Map.of("status", "UP")
		);
	}

	@GetMapping("/dashboard/summary")
	public ApiResponse<DashboardSummaryResponse> getSummary() {
		return ApiResponse.ok("Factory dashboard summary loaded", dashboardService.getSummary());
	}
}
