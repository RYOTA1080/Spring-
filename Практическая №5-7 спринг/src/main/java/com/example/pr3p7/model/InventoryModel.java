package com.example.pr3p7.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "inventory")
public class InventoryModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotNull(message = "Поле обязательно для заполнения")
    @Positive(message = "Значение должно быть больше нуля")
    @Column(name = "product_id")
    private Integer productId;

    @NotNull(message = "Поле обязательно для заполнения")
    @ManyToOne
    @JoinColumn(name = "warehouse_id", nullable = false)
    private WarehouseModel warehouse;

    @NotNull(message = "Поле обязательно для заполнения")
    @PositiveOrZero(message = "Значение не может быть отрицательным")
    @Column(name = "quantity_on_warehouse")
    private Integer quantityOnWarehouse;
    public InventoryModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public WarehouseModel getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(WarehouseModel warehouse) {
        this.warehouse = warehouse;
    }

    public Integer getQuantityOnWarehouse() {
        return quantityOnWarehouse;
    }

    public void setQuantityOnWarehouse(Integer quantityOnWarehouse) {
        this.quantityOnWarehouse = quantityOnWarehouse;
    }
}
