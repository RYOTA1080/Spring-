package com.example.pr3p7.controller;

import com.example.pr3p7.model.ShipmentModel;
import com.example.pr3p7.service.ShipmentService;
import com.example.pr3p7.service.OrderService;
import com.example.pr3p7.service.WarehouseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ShipmentController {

    private static final int PAGE_SIZE = 10;

    private final ShipmentService shipmentService;
    private final OrderService orderService;
    private final WarehouseService warehouseService;

    public ShipmentController(ShipmentService shipmentService,
                            OrderService orderService,
                            WarehouseService warehouseService) {
        this.shipmentService = shipmentService;
        this.orderService = orderService;
        this.warehouseService = warehouseService;
    }

    @GetMapping("/shipments")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String searchField,
                       @RequestParam(required = false) String searchValue,
                       Model model) {
        fillList(model, page, searchField, searchValue);
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new ShipmentModel());
        }
        return "shipmentList";
    }

    @PostMapping("/shipments/add")
    public String add(@Valid @ModelAttribute("form") ShipmentModel form,
                      BindingResult result,
                      @RequestParam(defaultValue = "1") int page,
                      @RequestParam(required = false) String searchField,
                      @RequestParam(required = false) String searchValue,
                      Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            return "shipmentList";
        }
        form.setId(null);
        shipmentService.save(form);
        return "redirect:/shipments";
    }

    @PostMapping("/shipments/update")
    public String update(@Valid @ModelAttribute("editForm") ShipmentModel editForm,
                         BindingResult result,
                         @RequestParam(defaultValue = "1") int page,
                         @RequestParam(required = false) String searchField,
                         @RequestParam(required = false) String searchValue,
                         Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            model.addAttribute("form", new ShipmentModel());
            model.addAttribute("updateErrors", errors(result));
            return "shipmentList";
        }
        shipmentService.save(editForm);
        return "redirect:/shipments";
    }

    @PostMapping("/shipments/delete")
    public String delete(@RequestParam Integer id) {
        shipmentService.delete(id);
        return "redirect:/shipments";
    }

    private void fillList(Model model, int page, String searchField, String searchValue) {
        List<ShipmentModel> all;
        if (searchValue != null && !searchValue.isBlank()) {
            all = shipmentService.search(searchField, searchValue);
        } else {
            all = shipmentService.findAll();
        }
        int totalPages = (int) Math.ceil((double) all.size() / PAGE_SIZE);
        if (totalPages == 0) {
            totalPages = 1;
        }
        if (page < 1) {
            page = 1;
        }
        if (page > totalPages) {
            page = totalPages;
        }
        int from = (page - 1) * PAGE_SIZE;
        List<ShipmentModel> items = new ArrayList<>();
        if (from < all.size()) {
            items = all.subList(from, Math.min(from + PAGE_SIZE, all.size()));
        }
        model.addAttribute("items", items);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", all.size());
        model.addAttribute("searchField", searchField);
        model.addAttribute("searchValue", searchValue);
        model.addAttribute("orders", orderService.findAll());
        model.addAttribute("warehouses", warehouseService.findAll());
    }

    private List<String> errors(BindingResult result) {
        List<String> messages = new ArrayList<>();
        for (FieldError error : result.getFieldErrors()) {
            messages.add(error.getField() + ": " + error.getDefaultMessage());
        }
        return messages;
    }
}
