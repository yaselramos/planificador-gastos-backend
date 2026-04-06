package com.control_gastos.control_gastos.service;

import com.control_gastos.control_gastos.controller.ExpenseController;
import com.control_gastos.control_gastos.entity.Budget;
import com.control_gastos.control_gastos.entity.Category;
import com.control_gastos.control_gastos.entity.Expense;
import com.control_gastos.control_gastos.repository.BudgetRepository;
import com.control_gastos.control_gastos.repository.CategoryRepository;
import com.control_gastos.control_gastos.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private BudgetRepository budgetRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    void saveAllMapsAndPersistsEveryExpense() {
        Budget budget = new Budget();
        budget.setId(7L);

        Category category = new Category();
        category.setId(2L);
        category.setName("Comida");

        when(budgetRepository.findById(7L)).thenReturn(Optional.of(budget));
        when(categoryRepository.findById(2L)).thenReturn(Optional.of(category));

        List<ExpenseController.ExpenseDto> request = List.of(
                new ExpenseController.ExpenseDto("tmp-1", new BigDecimal("10.25"), "Cafe", "2", "2026-04-01T08:00:00Z"),
                new ExpenseController.ExpenseDto("tmp-2", new BigDecimal("25.00"), "Almuerzo", "2", "2026-04-02T12:30:00Z")
        );

        int saved = expenseService.saveAll(7L, request);

        assertEquals(2, saved);
        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);
        verify(expenseRepository, times(2)).save(captor.capture());

        List<Expense> savedExpenses = captor.getAllValues();
        assertEquals("Cafe", savedExpenses.get(0).getDescription());
        assertEquals(new BigDecimal("10.25"), savedExpenses.get(0).getAmount());
        assertEquals(LocalDate.of(2026, 4, 1), savedExpenses.get(0).getExpenseDate());
        assertEquals(category, savedExpenses.get(0).getCategory());
        assertEquals(budget, savedExpenses.get(0).getBudget());
    }

    @Test
    void saveAllUsesNullBudgetWhenBudgetDoesNotExist() {
        Category category = new Category();
        category.setId(4L);

        when(budgetRepository.findById(99L)).thenReturn(Optional.empty());
        when(categoryRepository.findById(4L)).thenReturn(Optional.of(category));

        List<ExpenseController.ExpenseDto> request = List.of(
                new ExpenseController.ExpenseDto("tmp-1", new BigDecimal("9.99"), "Bus", "4", "2026-04-03T09:00:00Z")
        );

        expenseService.saveAll(99L, request);

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);
        verify(expenseRepository).save(captor.capture());
        assertNull(captor.getValue().getBudget());
        assertEquals(category, captor.getValue().getCategory());
    }

    @Test
    void formatDateParsesIsoOffsetDate() {
        LocalDate parsed = expenseService.formatDate("2026-04-06T15:45:00-03:00");

        assertEquals(LocalDate.of(2026, 4, 6), parsed);
    }
}

