package com.control_gastos.control_gastos.service;

import com.control_gastos.control_gastos.entity.Budget;
import com.control_gastos.control_gastos.repository.BudgetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;

    public BudgetService(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }
    @Transactional
    public Budget save(BigDecimal budget) {
        Budget obj  = new Budget();
        obj.setAmount(budget);
        return budgetRepository.save(obj);
    }
}
