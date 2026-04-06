package com.control_gastos.control_gastos.controller;

import com.control_gastos.control_gastos.service.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CantegoryController {

    private final CategoryService categoryService;
    public CantegoryController(CategoryService categoryService) {
        this.categoryService = categoryService;

    }

    @GetMapping("/categories")
    public Object getAllCategories() {
        return categoryService.findAll();
    }
}
