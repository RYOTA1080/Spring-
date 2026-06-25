package com.example.pr3p7.converter;

import com.example.pr3p7.model.WarehouseModel;
import com.example.pr3p7.service.WarehouseService;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToWarehouseConverter implements Converter<String, WarehouseModel> {

    private final WarehouseService warehouseService;

    public StringToWarehouseConverter(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @Override
    public WarehouseModel convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            return warehouseService.findById(Integer.valueOf(source)).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
