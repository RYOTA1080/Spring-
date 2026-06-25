package com.example.pr3p7.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
public class CustomerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 40, message = "Не более 40 символов")
    @Column(name = "name", length = 40)
    private String name;

    @NotNull(message = "Поле обязательно для заполнения")
    @Positive(message = "Значение должно быть больше нуля")
    @Column(name = "roles_id")
    private Integer rolesId;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 30, message = "Не более 30 символов")
    @Column(name = "address", length = 30)
    private String address;

    @NotBlank(message = "Поле обязательно для заполнения")
    @Size(max = 20, message = "Не более 20 символов")
    @Column(name = "phone", length = 20)
    private String phone;

    @OneToMany(mappedBy = "customer")
    private List<OrderModel> orders = new ArrayList<>();
    public CustomerModel() {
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

    public Integer getRolesId() {
        return rolesId;
    }

    public void setRolesId(Integer rolesId) {
        this.rolesId = rolesId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<OrderModel> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderModel> orders) {
        this.orders = orders;
    }
}
