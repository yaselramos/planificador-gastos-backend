package com.control_gastos.control_gastos.repository;

import com.control_gastos.control_gastos.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
