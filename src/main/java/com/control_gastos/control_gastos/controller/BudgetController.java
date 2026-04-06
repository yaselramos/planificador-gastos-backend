package com.control_gastos.control_gastos.controller;

import com.control_gastos.control_gastos.entity.Budget;
import com.control_gastos.control_gastos.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class BudgetController {
    @Autowired
    private BudgetService budgetService;

    public record BudgetRequest(BigDecimal amount) {}

    @PostMapping("/budget")
    public Budget saveBudget(@RequestBody BudgetRequest request) {

        return budgetService.save(request.amount());
    }
}
