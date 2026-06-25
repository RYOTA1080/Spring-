package com.example.pr3p7.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Entity
@Table(name = "shipments")
public class ShipmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotNull(message = "Поле обязательно для заполнения")
    @Positive(message = "Значение должно быть больше нуля")
    @Column(name = "order_id")
    private Integer orderId;

    @NotNull(message = "Поле обязательно для заполнения")
    @Positive(message = "Значение должно быть больше нуля")
    @Column(name = "warehouse_id")
    private Integer warehouseId;

    @NotNull(message = "Поле обязательно для заполнения")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "shipped_date")
    private LocalDate shippedDate;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 30, message = "Не более 30 символов")
    @Column(name = "carrier_name", length = 30)
    private String carrierName;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 30, message = "Не более 30 символов")
    @Column(name = "tracking_number", length = 30)
    private String trackingNumber;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 10, message = "Не более 10 символов")
    @Column(name = "status", length = 10)
    private String status;
    public ShipmentModel() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Integer warehouseId) {
        this.warehouseId = warehouseId;
    }

    public LocalDate getShippedDate() {
        return shippedDate;
    }

    public void setShippedDate(LocalDate shippedDate) {
        this.shippedDate = shippedDate;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
