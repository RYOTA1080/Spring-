package com.example.pr3p7.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "warehouse")
public class WarehouseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 30, message = "Не более 30 символов")
    @Column(name = "name", length = 30)
    private String name;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 30, message = "Не более 30 символов")
    @Column(name = "address", length = 30)
    private String address;

    @OneToMany(mappedBy = "warehouse")
    private List<ShipmentModel> shipments = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<InventoryModel> inventories = new ArrayList<>();
    public WarehouseModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<ShipmentModel> getShipments() {
        return shipments;
    }

    public void setShipments(List<ShipmentModel> shipments) {
        this.shipments = shipments;
    }

    public List<InventoryModel> getInventories() {
        return inventories;
    }

    public void setInventories(List<InventoryModel> inventories) {
        this.inventories = inventories;
    }
}
