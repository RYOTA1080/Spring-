package com.example.pr3p7.repository;

import com.example.pr3p7.model.ShipmentModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShipmentRepository extends JpaRepository<ShipmentModel, Integer> {

    List<ShipmentModel> findByOrder_Id(Integer value);

    List<ShipmentModel> findByWarehouse_NameContainingIgnoreCase(String value);

    List<ShipmentModel> findByCarrierNameContainingIgnoreCase(String value);

    List<ShipmentModel> findByTrackingNumberContainingIgnoreCase(String value);

    List<ShipmentModel> findByStatusContainingIgnoreCase(String value);
}
