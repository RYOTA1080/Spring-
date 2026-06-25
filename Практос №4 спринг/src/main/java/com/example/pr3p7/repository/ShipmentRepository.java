package com.example.pr3p7.repository;

import com.example.pr3p7.model.ShipmentModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShipmentRepository extends JpaRepository<ShipmentModel, Integer> {

    List<ShipmentModel> findByOrderId(Integer orderId);

    List<ShipmentModel> findByWarehouseId(Integer warehouseId);

    List<ShipmentModel> findByCarrierNameContainingIgnoreCase(String carrierName);

    List<ShipmentModel> findByTrackingNumberContainingIgnoreCase(String trackingNumber);

    List<ShipmentModel> findByStatusContainingIgnoreCase(String status);
}
