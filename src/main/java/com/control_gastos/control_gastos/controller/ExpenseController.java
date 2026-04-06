package com.control_gastos.control_gastos.controller;

import com.control_gastos.control_gastos.service.ExpenseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ExpenseController {
    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/budgets/{budgetId}/expenses")
    public ResponseEntity<?> saveExpenses(
            @PathVariable Long budgetId,
            @Valid @RequestBody SaveExpensesRequest request
    ) {
        expenseService.saveAll(budgetId, request.expenses());
        return ResponseEntity.ok().build();
    }

    public record SaveExpensesRequest(@NotEmpty(message = "expenses no puede estar vacio") List<@Valid ExpenseDto> expenses) {}

    public record ExpenseDto(
            String id,
            @NotNull(message = "amount es obligatorio")
            @Positive(message = "amount debe ser mayor que 0")
            BigDecimal amount,
            @NotBlank(message = "description es obligatorio")
            @Size(max = 150, message = "description no puede superar 150 caracteres")
            String description,
            @NotBlank(message = "category es obligatorio")
            @Pattern(regexp = "\\d+", message = "category debe ser numerica")
            String category,
            @NotBlank(message = "date es obligatorio")
            String date
    ) {}

    public record SaveExpensesResponse(int savedCount) {}
}
