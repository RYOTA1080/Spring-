package com.example.pr3p7.controller;

import com.example.pr3p7.model.RolesModel;
import com.example.pr3p7.service.RolesService;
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
public class RolesController {

    private static final int PAGE_SIZE = 10;

    private final RolesService rolesService;

    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping("/roles")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(required = false) String searchField,
                       @RequestParam(required = false) String searchValue,
                       Model model) {
        fillList(model, page, searchField, searchValue);
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new RolesModel());
        }
        return "rolesList";
    }

    @PostMapping("/roles/add")
    public String add(@Valid @ModelAttribute("form") RolesModel form,
                      BindingResult result,
                      @RequestParam(defaultValue = "1") int page,
                      @RequestParam(required = false) String searchField,
                      @RequestParam(required = false) String searchValue,
                      Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            return "rolesList";
        }
        form.setId(null);
        rolesService.save(form);
        return "redirect:/roles";
    }

    @PostMapping("/roles/update")
    public String update(@Valid @ModelAttribute("editForm") RolesModel editForm,
                         BindingResult result,
                         @RequestParam(defaultValue = "1") int page,
                         @RequestParam(required = false) String searchField,
                         @RequestParam(required = false) String searchValue,
                         Model model) {
        if (result.hasErrors()) {
            fillList(model, page, searchField, searchValue);
            model.addAttribute("form", new RolesModel());
            model.addAttribute("updateErrors", errors(result));
            return "rolesList";
        }
        rolesService.save(editForm);
        return "redirect:/roles";
    }

    @PostMapping("/roles/delete")
    public String delete(@RequestParam Integer id) {
        rolesService.delete(id);
        return "redirect:/roles";
    }

    private void fillList(Model model, int page, String searchField, String searchValue) {
        List<RolesModel> all;
        if (searchValue != null && !searchValue.isBlank()) {
            all = rolesService.search(searchField, searchValue);
        } else {
            all = rolesService.findAll();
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
        List<RolesModel> items = new ArrayList<>();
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
