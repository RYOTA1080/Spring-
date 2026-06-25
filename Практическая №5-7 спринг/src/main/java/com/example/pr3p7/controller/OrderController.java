package com.example.pr3p7.controller;

import com.example.pr3p7.model.OrderModel;
import com.example.pr3p7.service.OrderService;
import com.example.pr3p7.service.CustomerService;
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
public class OrderController {

    private static final int PAGE_SIZE = 10;

    private final OrderService orderService;
    private final CustomerService customerService;

    public OrderController(OrderService orderService,
                            CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    @GetMapping("/orders")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String searchField,
                       @RequestParam(required = false) String searchValue,
                       Model model) {
        fillList(model, page, searchField, searchValue);
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new OrderModel());
        }
        return "orderList";
    }

    @PostMapping("/orders/add")
    public String add(@Valid @ModelAttribute("form") OrderModel form,
                      BindingResult result,
                      @RequestParam(defaultValue = "1") int page,
                      @RequestParam(required = false) String searchField,
                      @RequestParam(required = false) String searchValue,
                      Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            return "orderList";
        }
        form.setId(null);
        orderService.save(form);
        return "redirect:/orders";
    }

    @PostMapping("/orders/update")
    public String update(@Valid @ModelAttribute("editForm") OrderModel editForm,
                         BindingResult result,
                         @RequestParam(defaultValue = "1") int page,
                         @RequestParam(required = false) String searchField,
                         @RequestParam(required = false) String searchValue,
                         Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            model.addAttribute("form", new OrderModel());
            model.addAttribute("updateErrors", errors(result));
            return "orderList";
        }
        orderService.save(editForm);
        return "redirect:/orders";
    }

    @PostMapping("/orders/delete")
    public String delete(@RequestParam Integer id) {
        orderService.delete(id);
        return "redirect:/orders";
    }

    private void fillList(Model model, int page, String searchField, String searchValue) {
        List<OrderModel> all;
        if (searchValue != null && !searchValue.isBlank()) {
            all = orderService.search(searchField, searchValue);
        } else {
            all = orderService.findAll();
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
        List<OrderModel> items = new ArrayList<>();
        if (from < all.size()) {
            items = all.subList(from, Math.min(from + PAGE_SIZE, all.size()));
        }
        model.addAttribute("items", items);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", all.size());
        model.addAttribute("searchField", searchField);
        model.addAttribute("searchValue", searchValue);
        model.addAttribute("customers", customerService.findAll());
    }

    private List<String> errors(BindingResult result) {
        List<String> messages = new ArrayList<>();
        for (FieldError error : result.getFieldErrors()) {
            messages.add(error.getField() + ": " + error.getDefaultMessage());
        }
        return messages;
    }
}
