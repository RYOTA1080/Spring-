package com.example.pr3p7.service;

import com.example.pr3p7.model.ShipmentModel;

import java.util.List;
import java.util.Optional;

public interface ShipmentService {

    List<ShipmentModel> findAll();

    Optional<ShipmentModel> findById(Integer id);

    List<ShipmentModel> search(String field, String value);

    ShipmentModel save(ShipmentModel shipment);

    void delete(Integer id);
}
