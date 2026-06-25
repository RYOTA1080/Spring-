package com.example.pr3p7.controller;

import com.example.pr3p7.model.InventoryModel;
import com.example.pr3p7.service.InventoryService;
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
public class InventoryController {

    private static final int PAGE_SIZE = 10;

    private final InventoryService inventoryService;
    private final WarehouseService warehouseService;

    public InventoryController(InventoryService inventoryService,
                            WarehouseService warehouseService) {
        this.inventoryService = inventoryService;
        this.warehouseService = warehouseService;
    }

    @GetMapping("/inventory")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String searchField,
                       @RequestParam(required = false) String searchValue,
                       Model model) {
        fillList(model, page, searchField, searchValue);
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new InventoryModel());
        }
        return "inventoryList";
    }

    @PostMapping("/inventory/add")
    public String add(@Valid @ModelAttribute("form") InventoryModel form,
                      BindingResult result,
                      @RequestParam(defaultValue = "1") int page,
                      @RequestParam(required = false) String searchField,
                      @RequestParam(required = false) String searchValue,
                      Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            return "inventoryList";
        }
        form.setId(null);
        inventoryService.save(form);
        return "redirect:/inventory";
    }

    @PostMapping("/inventory/update")
    public String update(@Valid @ModelAttribute("editForm") InventoryModel editForm,
                         BindingResult result,
                         @RequestParam(defaultValue = "1") int page,
                         @RequestParam(required = false) String searchField,
                         @RequestParam(required = false) String searchValue,
                         Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            model.addAttribute("form", new InventoryModel());
            model.addAttribute("updateErrors", errors(result));
            return "inventoryList";
        }
        inventoryService.save(editForm);
        return "redirect:/inventory";
    }

    @PostMapping("/inventory/delete")
    public String delete(@RequestParam Integer id) {
        inventoryService.delete(id);
        return "redirect:/inventory";
    }

    private void fillList(Model model, int page, String searchField, String searchValue) {
        List<InventoryModel> all;
        if (searchValue != null && !searchValue.isBlank()) {
            all = inventoryService.search(searchField, searchValue);
        } else {
            all = inventoryService.findAll();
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
        List<InventoryModel> items = new ArrayList<>();
        if (from < all.size()) {
            items = all.subList(from, Math.min(from + PAGE_SIZE, all.size()));
        }
        model.addAttribute("items", items);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", all.size());
        model.addAttribute("searchField", searchField);
        model.addAttribute("searchValue", searchValue);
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
