package com.control_gastos.control_gastos.repository;

import com.control_gastos.control_gastos.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,  Long> {
}
