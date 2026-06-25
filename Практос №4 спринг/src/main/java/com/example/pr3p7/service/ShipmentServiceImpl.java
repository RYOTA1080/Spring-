package com.example.pr3p7.service;

import com.example.pr3p7.model.ShipmentModel;
import com.example.pr3p7.repository.ShipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    @Override
    public List<ShipmentModel> findAll() {
        return shipmentRepository.findAll();
    }

    @Override
    public Optional<ShipmentModel> findById(Integer id) {
        return shipmentRepository.findById(id);
    }

    @Override
    public List<ShipmentModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return shipmentRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return shipmentRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "orderId":
                try {
                    return shipmentRepository.findByOrderId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "warehouseId":
                try {
                    return shipmentRepository.findByWarehouseId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "carrierName":
                return shipmentRepository.findByCarrierNameContainingIgnoreCase(v);
            case "trackingNumber":
                return shipmentRepository.findByTrackingNumberContainingIgnoreCase(v);
            case "status":
                return shipmentRepository.findByStatusContainingIgnoreCase(v);
            default:
                return shipmentRepository.findAll();
        }
    }

    @Override
    public ShipmentModel save(ShipmentModel shipment) {
        return shipmentRepository.save(shipment);
    }

    @Override
    public void delete(Integer id) {
        shipmentRepository.deleteById(id);
    }
}
