package com.example.pr3p7.repository;

import com.example.pr3p7.model.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryModel, Integer> {

    List<InventoryModel> findByProductId(Integer productId);

    List<InventoryModel> findByWarehouseId(Integer warehouseId);

    List<InventoryModel> findByQuantityOnWarehouse(Integer quantityOnWarehouse);
}
