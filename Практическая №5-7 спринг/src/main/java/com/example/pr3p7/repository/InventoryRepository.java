package com.example.pr3p7.repository;

import com.example.pr3p7.model.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryModel, Integer> {

    List<InventoryModel> findByProductId(Integer value);

    List<InventoryModel> findByWarehouse_NameContainingIgnoreCase(String value);

    List<InventoryModel> findByQuantityOnWarehouse(Integer value);
}
