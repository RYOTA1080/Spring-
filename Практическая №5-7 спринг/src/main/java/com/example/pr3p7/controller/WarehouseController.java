package com.example.pr3p7.controller;

import com.example.pr3p7.model.WarehouseModel;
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
public class WarehouseController {

    private static final int PAGE_SIZE = 10;

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/warehouses")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String searchField,
                       @RequestParam(required = false) String searchValue,
                       Model model) {
        fillList(model, page, searchField, searchValue);
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new WarehouseModel());
        }
        return "warehouseList";
    }

    @PostMapping("/warehouses/add")
    public String add(@Valid @ModelAttribute("form") WarehouseModel form,
                      BindingResult result,
                      @RequestParam(defaultValue = "1") int page,
                      @RequestParam(required = false) String searchField,
                      @RequestParam(required = false) String searchValue,
                      Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            return "warehouseList";
        }
        form.setId(null);
        warehouseService.save(form);
        return "redirect:/warehouses";
    }

    @PostMapping("/warehouses/update")
    public String update(@Valid @ModelAttribute("editForm") WarehouseModel editForm,
                         BindingResult result,
                         @RequestParam(defaultValue = "1") int page,
                         @RequestParam(required = false) String searchField,
                         @RequestParam(required = false) String searchValue,
                         Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            model.addAttribute("form", new WarehouseModel());
            model.addAttribute("updateErrors", errors(result));
            return "warehouseList";
        }
        warehouseService.save(editForm);
        return "redirect:/warehouses";
    }

    @PostMapping("/warehouses/delete")
    public String delete(@RequestParam Integer id) {
        warehouseService.delete(id);
        return "redirect:/warehouses";
    }

    private void fillList(Model model, int page, String searchField, String searchValue) {
        List<WarehouseModel> all;
        if (searchValue != null && !searchValue.isBlank()) {
            all = warehouseService.search(searchField, searchValue);
        } else {
            all = warehouseService.findAll();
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
        List<WarehouseModel> items = new ArrayList<>();
        if (from < all.size()) {
            items = all.subList(from, Math.min(from + PAGE_SIZE, all.size()));
        }
        model.addAttribute("items", items);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", all.size());
        model.addAttribute("searchField", searchField);
        model.addAttribute("searchValue", searchValue);
    }

    private List<String> errors(BindingResult result) {
        List<String> messages = new ArrayList<>();
        for (FieldError error : result.getFieldErrors()) {
            messages.add(error.getField() + ": " + error.getDefaultMessage());
        }
        return messages;
    }
}
