package com.control_gastos.control_gastos.repository;

import com.control_gastos.control_gastos.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
}
