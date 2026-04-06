package com.control_gastos.control_gastos.service;

import com.control_gastos.control_gastos.controller.ExpenseController;
import com.control_gastos.control_gastos.entity.Budget;
import com.control_gastos.control_gastos.entity.Category;
import com.control_gastos.control_gastos.entity.Expense;
import com.control_gastos.control_gastos.repository.BudgetRepository;
import com.control_gastos.control_gastos.repository.CategoryRepository;
import com.control_gastos.control_gastos.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository, BudgetRepository budgetRepository,
                          CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
    }

@Transactional
    public int saveAll(Long id,List<ExpenseController.ExpenseDto> expenses) {
        // mapear y guardar en DB
        Budget budget = budgetRepository.findById(id).orElse(null);

        // repository.saveAll(...)
         for (ExpenseController.ExpenseDto expenseDto : expenses) {
                Expense expense = new Expense();
                expense.setDescription(expenseDto.description());
                expense.setAmount(expenseDto.amount());
                expense.setExpenseDate(formatDate(expenseDto.date()));
                expense.setBudget(budget);
             Category cat=categoryRepository.findById(Long.parseLong(expenseDto.category())).orElse(null);
             expense.setCategory(cat);
                expenseRepository.save(expense);
         }
        return expenses.size();
    }
    public LocalDate formatDate(String date){
     return OffsetDateTime
                .parse(date)
                .toLocalDate();
    }
}
