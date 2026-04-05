package com.ljw.factory.domain.inventory.repository;

import com.ljw.factory.domain.inventory.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
}
