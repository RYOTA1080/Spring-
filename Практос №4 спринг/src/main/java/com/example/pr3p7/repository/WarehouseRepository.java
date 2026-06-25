package com.example.pr3p7.repository;

import com.example.pr3p7.model.WarehouseModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WarehouseRepository extends JpaRepository<WarehouseModel, Integer> {

    List<WarehouseModel> findByNameContainingIgnoreCase(String name);

    List<WarehouseModel> findByAddressContainingIgnoreCase(String address);
}
